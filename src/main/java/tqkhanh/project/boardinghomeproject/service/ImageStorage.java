package tqkhanh.project.boardinghomeproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

@Slf4j
@Service
public class ImageStorage {

    private static final long MAX_IMAGE_BYTES = 5 * 1024 * 1024;
    private static final Map<String, String> EXTENSIONS = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "image/webp", ".webp",
            "image/gif", ".gif",
            "image/avif", ".avif"
    );
    private static final Pattern MANAGED_FILENAME =
            Pattern.compile("[0-9a-f-]{36}\\.(jpg|png|webp|gif|avif)");

    private final Path localDirectory;
    private final String publicStorageUrl;
    private final String bucket;
    private final RestClient storageClient;

    public ImageStorage(
            @Value("${file.upload-dir}") String uploadDir,
            @Value("${SUPABASE_STORAGE_URL:}") String projectUrl,
            @Value("${SUPABASE_STORAGE_SECRET_KEY:}") String secretKey,
            @Value("${SUPABASE_STORAGE_BUCKET:boardinghome-images}") String bucket
    ) {
        this.localDirectory = Path.of(uploadDir);
        this.bucket = bucket;
        if (projectUrl.isBlank() && secretKey.isBlank()) {
            publicStorageUrl = null;
            storageClient = null;
            return;
        }
        if (!secretKey.startsWith("sb_secret_") || !bucket.matches("[a-z0-9][a-z0-9-]*")) {
            throw new IllegalArgumentException("Cấu hình khóa hoặc bucket Supabase Storage không hợp lệ");
        }
        URI project = URI.create(projectUrl.strip());
        if (!"https".equals(project.getScheme()) || project.getHost() == null || project.getUserInfo() != null
                || !List.of("", "/").contains(project.getPath())
                || project.getQuery() != null || project.getFragment() != null) {
            throw new IllegalArgumentException("SUPABASE_STORAGE_URL phải là URL HTTPS của project Supabase");
        }

        String storageUrl = project.resolve("/storage/v1").toString();
        publicStorageUrl = storageUrl + "/object/public/" + bucket;
        var requestFactory = new JdkClientHttpRequestFactory(HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5)).build());
        requestFactory.setReadTimeout(Duration.ofSeconds(20));
        storageClient = RestClient.builder()
                .baseUrl(storageUrl)
                .defaultHeader("apikey", secretKey)
                .requestFactory(requestFactory)
                .build();
    }

    public String upload(MultipartFile file) {
        return upload(file, "");
    }

    public String uploadRoomImage(MultipartFile file, Long roomId) {
        return upload(file, roomImagePrefix(roomId));
    }

    public boolean isManagedRoomImage(String url) {
        return (publicStorageUrl != null && url.startsWith(publicStorageUrl + "/rooms/"))
                || url.startsWith(localPublicUrl() + "/rooms/");
    }

    public void deleteRoomImage(Long roomId, String url) {
        String roomPrefix = roomImagePrefix(roomId);
        String cloudPrefix = publicStorageUrl + "/" + roomPrefix;
        if (publicStorageUrl != null && url.startsWith(cloudPrefix)) {
            String filename = url.substring(cloudPrefix.length());
            if (MANAGED_FILENAME.matcher(filename).matches()) {
                deleteStoredObject(roomPrefix + filename);
            }
            return;
        }

        String localPrefix = localPublicUrl() + "/" + roomPrefix;
        if (url.startsWith(localPrefix)) {
            String filename = url.substring(localPrefix.length());
            if (MANAGED_FILENAME.matcher(filename).matches()) {
                try {
                    Files.deleteIfExists(localDirectory.resolve(roomPrefix + filename));
                } catch (IOException e) {
                    throw new IllegalStateException("Không thể xóa tệp ảnh", e);
                }
            }
        }
    }

    private String upload(MultipartFile file, String prefix) {
        if (file.isEmpty() || file.getSize() > MAX_IMAGE_BYTES) {
            throw new IllegalArgumentException("Chọn ảnh có dung lượng từ 1 byte đến 5 MB");
        }
        String contentType = file.getContentType();
        String extension = contentType == null ? null : EXTENSIONS.get(contentType);
        if (extension == null) {
            throw new IllegalArgumentException("Chỉ hỗ trợ ảnh JPG, PNG, WebP, GIF và AVIF");
        }
        String key = prefix + UUID.randomUUID() + extension;

        if (storageClient != null) {
            try {
                storageClient.post()
                        .uri("/object/" + bucket + "/" + key)
                        .contentType(MediaType.parseMediaType(contentType))
                        .contentLength(file.getSize())
                        .header("Cache-Control", "max-age=60")
                        .body(file.getResource())
                        .retrieve()
                        .toBodilessEntity();
                return publicStorageUrl + "/" + key;
            } catch (RestClientException e) {
                throw storageFailure("tải lên", e);
            }
        }

        Path target = localDirectory.resolve(key);
        try (var contents = file.getInputStream()) {
            Files.createDirectories(target.getParent());
            Files.copy(contents, target);
            return localPublicUrl() + "/" + key;
        } catch (IOException e) {
            throw new IllegalStateException("Không thể lưu tệp ảnh", e);
        }
    }

    private void deleteStoredObject(String key) {
        try {
            storageClient.method(HttpMethod.DELETE)
                    .uri("/object/" + bucket)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("prefixes", List.of(key)))
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException e) {
            throw storageFailure("xóa", e);
        }
    }

    private ResponseStatusException storageFailure(String action, RestClientException error) {
        String status = error instanceof RestClientResponseException response
                ? response.getStatusCode().toString() : error.getClass().getSimpleName();
        log.warn("Supabase Storage không thể {} ảnh ({}).", action, status);
        return new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Không thể " + action + " ảnh trên kho lưu trữ");
    }

    private static String roomImagePrefix(Long roomId) {
        return "rooms/" + roomId + "/";
    }

    private static String localPublicUrl() {
        return ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString() + "/uploads";
    }
}
