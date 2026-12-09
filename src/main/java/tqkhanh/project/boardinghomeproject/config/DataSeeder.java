package tqkhanh.project.boardinghomeproject.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import tqkhanh.project.boardinghomeproject.entity.AdministrativeUnit;
import tqkhanh.project.boardinghomeproject.entity.Amenity;
import tqkhanh.project.boardinghomeproject.entity.BoardingHouse;
import tqkhanh.project.boardinghomeproject.entity.Profile;
import tqkhanh.project.boardinghomeproject.entity.Role;
import tqkhanh.project.boardinghomeproject.entity.Room;
import tqkhanh.project.boardinghomeproject.entity.RoomImage;
import tqkhanh.project.boardinghomeproject.entity.User;
import tqkhanh.project.boardinghomeproject.repository.AdministrativeUnitRepository;
import tqkhanh.project.boardinghomeproject.repository.AmenityRepository;
import tqkhanh.project.boardinghomeproject.repository.BoardingHouseRepository;
import tqkhanh.project.boardinghomeproject.repository.ProfileRepository;
import tqkhanh.project.boardinghomeproject.repository.UserRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final String LEGACY_SEED_EMAIL = "danh-muc-ha-noi@boardinghome.invalid";
    private static final String LANDLORD_EMAIL = "chu-tro-1@boardinghome.invalid";
    private static final String LANDLORD_PHONE = "0789544971";
    private static final List<String> DEFAULT_AMENITIES = List.of(
            "Wifi", "Máy lạnh", "Gác lửng", "Giờ giấc tự do",
            "Chỗ để xe", "Máy giặt chung", "Ban công", "Cửa sổ", "Nội thất cơ bản"
    );

    private final AmenityRepository amenityRepository;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;
    private final BoardingHouseRepository houseRepository;
    private final AdministrativeUnitRepository administrativeUnitRepository;
    private final EntityManager entityManager;

    @Value("${app.seed.vietnam-rentals:false}")
    private boolean seedVietnamRentals;

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void run(String... args) {
        if (amenityRepository.count() == 0) {
            amenityRepository.saveAll(DEFAULT_AMENITIES.stream()
                    .map(name -> Amenity.builder().name(name).build())
                    .toList());
        }
        if (!seedVietnamRentals) return;

        User landlord = userRepository.findByEmail(LANDLORD_EMAIL).orElseGet(this::createLandlord);
        entityManager.lock(landlord, LockModeType.PESSIMISTIC_WRITE);
        seedAdministrativeUnits();
        List<BoardingHouse> existingHouses = new ArrayList<>(houseRepository.findByLandlordId(landlord.getId()));
        userRepository.findByEmail(LEGACY_SEED_EMAIL)
                .ifPresent(legacy -> existingHouses.addAll(houseRepository.findByLandlordId(legacy.getId())));

        int added = 0;
        for (VietnamRentalSeedData.House listing : VietnamRentalSeedData.HOUSES) {
            VietnamRentalSeedData.Ward ward = listing.ward();
            String address = String.join(", ", listing.streetAddress(), ward.name(), ward.province());
            BoardingHouse existing = existingHouses.stream()
                    .filter(house -> address.equals(house.getAddress()) || listing.name().equals(house.getName()))
                    .findFirst()
                    .orElse(null);
            if (existing != null) {
                existing.setLandlord(landlord);
                backfillImages(existing, listing);
                continue;
            }

            BoardingHouse house = BoardingHouse.builder()
                    .landlord(landlord)
                    .name(listing.name())
                    .address(address)
                    .ward(ward.name())
                    .city(ward.province())
                    .latitude(BigDecimal.valueOf(listing.latitude()))
                    .longitude(BigDecimal.valueOf(listing.longitude()))
                    .description("Khu vực " + listing.locality()
                            + ". Danh mục tham khảo, vị trí ghim gần đúng. Nguồn tin: " + listing.sourceUrl())
                    .build();
            for (VietnamRentalSeedData.Listing roomListing : listing.rooms()) {
                house.getRooms().add(createRoom(house, listing, roomListing));
            }
            houseRepository.save(house);
            added++;
        }
        log.info("Đã bổ sung {} tòa nhà vào danh mục thuê tham khảo", added);
    }

    private User createLandlord() {
        if (profileRepository.existsByPhone(LANDLORD_PHONE)) {
            throw new IllegalStateException("Số điện thoại của chủ trọ mẫu đã thuộc về tài khoản khác");
        }
        User landlord = User.builder()
                .email(LANDLORD_EMAIL)
                .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                .role(Role.LANDLORD)
                .profileCompleted(true)
                .build();
        landlord.setProfile(Profile.builder()
                .user(landlord)
                .fullName("Chủ trọ 1")
                .phone(LANDLORD_PHONE)
                .bio("Tài khoản quản lý nhà trọ mẫu trên BoardingHome.")
                .build());
        return userRepository.save(landlord);
    }

    private void backfillImages(BoardingHouse house, VietnamRentalSeedData.House listing) {
        for (VietnamRentalSeedData.Listing roomListing : listing.rooms()) {
            String sourceId = " · #" + roomListing.sourceId();
            house.getRooms().stream()
                    .filter(room -> room.getTitle().endsWith(sourceId))
                    .findFirst()
                    .ifPresent(room -> addSeedImages(room, listing, roomListing));
        }
    }

    private void seedAdministrativeUnits() {
        Set<String> existingCodes = administrativeUnitRepository.findAll().stream()
                .map(AdministrativeUnit::getCode)
                .collect(Collectors.toSet());
        for (VietnamRentalSeedData.Ward ward : VietnamRentalSeedData.WARDS) {
            if (!existingCodes.contains(ward.code())
                    && !administrativeUnitRepository.existsByNameAndProvince(ward.name(), ward.province())) {
                administrativeUnitRepository.save(new AdministrativeUnit(null, ward.code(), ward.name(), ward.province()));
            }
        }
    }

    private Room createRoom(BoardingHouse house, VietnamRentalSeedData.House listing,
                            VietnamRentalSeedData.Listing roomListing) {
        String layout = roomListing.bedrooms() == 0
                ? "Studio"
                : "Căn hộ " + roomListing.bedrooms() + " phòng ngủ";
        BigDecimal area = BigDecimal.valueOf(roomListing.area()).stripTrailingZeros();
        String bathroomInfo = roomListing.bathrooms() == 0 ? "" : ", " + roomListing.bathrooms() + " phòng tắm";
        String priceInfo = roomListing.usdPerMonth() == null ? ""
                : " Giá nguồn %d USD/tháng, quy đổi theo tỷ giá mẫu 26.000 VND/USD.".formatted(roomListing.usdPerMonth());
        String source = roomListing.sourceUrl() == null ? listing.sourceUrl() : roomListing.sourceUrl();
        String photoInfo = roomListing.photoUrl() == null ? "Ảnh đại diện của tòa hoặc của một căn đã đăng."
                : "Ảnh theo tin đăng của căn.";
        Room room = Room.builder()
                .house(house)
                .title(layout + " · " + area.toPlainString() + " m² · #" + roomListing.sourceId())
                .price(BigDecimal.valueOf(roomListing.vndPerMonth()))
                .area(area)
                .maxOccupants(Math.max(2, roomListing.bedrooms() * 2))
                .description("""
                        %s, diện tích %s m²%s.%s
                        %s Giá và sức chứa dùng để tham khảo.
                        Nguồn (mã tin %d): %s
                        """.formatted(layout, area.toPlainString(), bathroomInfo, priceInfo,
                        photoInfo, roomListing.sourceId(), source).strip())
                .build();
        addSeedImages(room, listing, roomListing);
        return room;
    }

    private void addSeedImages(Room room, VietnamRentalSeedData.House house, VietnamRentalSeedData.Listing listing) {
        Set<String> existingUrls = room.getImages().stream()
                .map(RoomImage::getImageUrl)
                .collect(Collectors.toSet());
        List<String> seedUrls = listing.photoUrl() == null
                ? List.of(house.photoUrl(), house.additionalPhotoUrl())
                : List.of(listing.photoUrl(), listing.additionalPhotoUrl());
        for (String url : seedUrls) {
            if (existingUrls.size() >= 2) break;
            if (existingUrls.add(url)) {
                room.getImages().add(RoomImage.builder()
                        .room(room)
                        .imageUrl(url)
                        .thumbnail(room.getImages().isEmpty())
                        .build());
            }
        }
    }
}
