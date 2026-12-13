# BoardingHome Backend

API Spring Boot cho ứng dụng tìm nhà trọ. Backend xử lý đăng ký, đăng nhập, tìm kiếm nhà trọ, quản lý phòng, đặt lịch xem phòng và nhắn tin. [Mã nguồn frontend](https://github.com/quockhanh4551190031/Boarding-Home-Project-Intern-React-Frontend)

## Chạy trên máy

Cần Java 21 trở lên. Sau khi cấu hình cơ sở dữ liệu, chạy lệnh sau từ thư mục backend.

```powershell
.\mvnw.cmd spring-boot:run
```

Trên macOS hoặc Linux, dùng `./mvnw spring-boot:run`. API mặc định ở `http://localhost:8080/api/v1`.

## Cấu hình ứng dụng

Tạo tệp `src/main/resources/application.properties` trên máy. Git đã bỏ qua tệp này. Thay các giá trị mẫu bằng thông tin của môi trường đang dùng.

```properties
spring.application.name=BoardingHomeProject
server.port=8080
jwt.secret=<Khoa_bi_mat_JWT_it_nhat_32_byte>
jwt.access-token-expiration=900000
jwt.refresh-token-expiration=604800000
gemini.api.key=<Khoa_API_Gemini>
file.upload-dir=uploads/rooms
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB
```

Thời hạn JWT tính bằng mili giây. Khi triển khai, có thể dùng các biến môi trường `JWT_SECRET`, `JWT_ACCESS_TOKEN_EXPIRATION`, `JWT_REFRESH_TOKEN_EXPIRATION`, `GEMINI_API_KEY` và `FILE_UPLOAD_DIR`.

### PostgreSQL trên Supabase

Trong Supabase Dashboard, mở **Connect → Session pooler** để lấy host, port, tên cơ sở dữ liệu và tên người dùng JDBC. Profile `supabase` mặc định dùng cổng `5432`, cơ sở dữ liệu `postgres` và yêu cầu TLS. [Hướng dẫn kết nối PostgreSQL của Supabase](https://supabase.com/docs/guides/database/connecting-to-postgres)

Để khởi động bằng một lệnh trên máy cá nhân, lưu cấu hình JDBC vào một tệp `supabase.properties` ngoài repository, ở nơi chỉ người được phép có thể đọc.

```properties
SUPABASE_DB_HOST=<Host_tu_Supabase>
SUPABASE_DB_PORT=5432
SUPABASE_DB_NAME=postgres
SUPABASE_DB_USERNAME=<Nguoi_dung_JDBC>
SUPABASE_DB_PASSWORD=<Mat_khau_co_so_du_lieu>
```

Thêm hai dòng sau vào `application.properties` cục bộ và thay đường dẫn ví dụ bằng đường dẫn tới tệp vừa tạo.

```properties
spring.profiles.active=supabase
spring.config.import=file:///C:/Users/<ten-tai-khoan>/.boardinghome/supabase.properties
```

Khi cung cấp cấu hình bằng biến môi trường, dùng `SPRING_PROFILES_ACTIVE=supabase` và các biến `SUPABASE_DB_*` nêu trên.

Profile mặc định dùng `update` để tạo schema `boardinghome` và các bảng ứng dụng. Với schema đã chuẩn bị, đặt `SUPABASE_DB_DDL_AUTO=validate` để chỉ kiểm tra cấu trúc khi khởi động. Có thể đặt `SUPABASE_DB_SSL_MODE=verify-full` và `SUPABASE_DB_SSL_ROOT_CERT` để xác minh chứng chỉ máy chủ. [Cấu hình TLS của Supabase](https://supabase.com/docs/guides/database/connecting-to-postgres#ssl)

Đặt `APP_SEED_VIETNAM_RENTALS=true` khi cần nạp 20 nhà trọ và 100 phòng mẫu vào cơ sở dữ liệu thử nghiệm. Việc chuyển bản ghi MariaDB và tệp ảnh đã tải lên cần thực hiện riêng.

### Supabase Storage cho ảnh tải lên

Tạo bucket công khai `boardinghome-images` để hiển thị ảnh nhà trọ. Giới hạn mỗi tệp là 5 MB và chấp nhận JPG, PNG, WebP, GIF, AVIF. Backend dùng khóa bí mật để ghi và xóa ảnh. Đặt các biến này trong môi trường backend, ví dụ dưới mục Environment trên Render.

```dotenv
SUPABASE_STORAGE_URL=https://<project-ref>.supabase.co
SUPABASE_STORAGE_SECRET_KEY=<khoa-sb_secret-cua-project>
```

Có thể đặt `SUPABASE_STORAGE_BUCKET` khi dùng bucket khác. Giữ khóa bí mật trong cấu hình backend. Khi hai biến trên để trống, backend dùng thư mục `file.upload-dir` cục bộ.

### MariaDB cục bộ

Khi dùng MariaDB, bỏ dòng kích hoạt và dòng import Supabase rồi điền cấu hình sau vào `application.properties`. Tạo cơ sở dữ liệu `boarding_home_db` trước khi chạy.

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/boarding_home_db
spring.datasource.username=<Nguoi_dung_MariaDB>
spring.datasource.password=<Mat_khau_MariaDB>
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MariaDBDialect
```

### Tuỳ chỉnh theo môi trường

```properties
# Mô hình chatbot
gemini.api.model=gemini-3-flash-preview
# Giới hạn đánh giá
review.rate-limit.max-per-hour=2
review.min-account-age-minutes=0
# Đọc thông tin chuyển tiếp khi chạy sau proxy
server.forward-headers-strategy=native
# Giới hạn đăng nhập và đăng ký
auth.login.max-failures-per-account-ip=5
auth.login.max-failures-per-account=20
auth.login.max-failures-per-ip=30
auth.login.lock-minutes=15
auth.register.max-per-ip-per-hour=20
# Giới hạn chatbot
chatbot.limit.per-minute=6
chatbot.limit.guest-per-day=30
chatbot.limit.user-per-day=80
chatbot.limit.global-per-day=100
# Giới hạn lịch xem phòng
app.timezone=Asia/Ho_Chi_Minh
viewing.min-lead-minutes=60
viewing.max-days-ahead=30
viewing.max-pending-per-tenant=5
viewing.max-per-day-per-tenant=10
```

## Quy tắc mật khẩu đăng ký

`POST /api/v1/auth/register` yêu cầu mật khẩu dài từ 6 đến 72 ký tự và có ít nhất một chữ hoa, một chữ thường, một ký tự đặc biệt và một chữ số. Khoảng trắng không được tính là ký tự đặc biệt. Nếu mật khẩu thiếu tiêu chí, API trả về HTTP `400` kèm thông báo. Quy tắc này áp dụng khi tạo tài khoản mới.
