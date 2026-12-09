# THIS IS BACKEND
## GOES TO [FRONTEND](https://github.com/quockhanh4551190031/Boarding-Home-Project-Intern-React-Frontend)

### Run command in Terminal
```
./mvnw spring-boot:run
```

### Environment Configuration

src/main/resources/application.properties
```
spring.application.name=<Your Application Name>
server.port=<Your Port>
# ===== Datasource =====
spring.datasource.url=<Your mysql datasource url>boarding_home_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&createDatabaseIfNotExist=true
spring.datasource.username=<Your DB username>
spring.datasource.password=<Your DB password>
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
# ===== JPA / Hibernate =====
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MariaDBDialect
# ===== JWT =====
jwt.secret=<Your JWT Secret Key 256-bit/32 byte HS256>
jwt.access-token-expiration=900000
jwt.refresh-token-expiration=604800000
# ==== GEMINI API ====
gemini.api.key=<Your Gemini API Key>
gemini.api.model=gemini-3-flash-preview
# ==== Upload image files ====
file.upload-dir=uploads/rooms
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB
# ==== Review ====
review.rate-limit.max-per-hour=2
review.min-account-age-minutes=0
# == Correctly retrieves client IP addresses behind proxies (Render, Nginx, etc.) and generates HTTPS image URLs. ==
server.forward-headers-strategy=native
# == Login, Register Limit (Set 0 to disable rules) ==
auth.login.max-failures-per-account-ip=5
auth.login.max-failures-per-account=20
auth.login.max-failures-per-ip=30
auth.login.lock-minutes=15
auth.register.max-per-ip-per-hour=20
# ==== Chatbot limit ====
chatbot.limit.per-minute=6
chatbot.limit.guest-per-day=30
chatbot.limit.user-per-day=80
chatbot.limit.global-per-day=100
# == Room Viewing Schedule (Set to 0 to Disable Quantity Limits) ==
app.timezone=Asia/Ho_Chi_Minh
viewing.min-lead-minutes=60
viewing.max-days-ahead=30
viewing.max-pending-per-tenant=5
viewing.max-per-day-per-tenant=10
```

## PostgreSQL trên Supabase

Backend có profile `supabase`. React tiếp tục gọi API Spring Boot và Spring Boot dùng JDBC để truy cập PostgreSQL. Đăng nhập vẫn dùng Spring Security và JWT của dự án.

1. Mở project trong Supabase Dashboard, chọn **Connect → Session pooler** và lấy **Host**, **Port**, **Database** và **User**. Session pooler dùng cổng `5432` và tương thích mạng IPv4. User có dạng `postgres.<project-ref>`. Kết nối **Direct** cũng dùng được trên mạng hỗ trợ IPv6, với host và user tương ứng từ Dashboard. [Hướng dẫn kết nối PostgreSQL của Supabase](https://supabase.com/docs/guides/database/connecting-to-postgres)
2. Đặt biến môi trường trong phiên PowerShell 7 dùng để chạy backend hoặc trong Run Configuration của IDE. Giá trị trong ví dụ cần thay bằng thông tin của project. Nhập mật khẩu database tại chỗ.

   ```powershell
   $env:SPRING_PROFILES_ACTIVE = 'supabase'
   $env:SUPABASE_DB_HOST = '<host từ Connect>'
   $env:SUPABASE_DB_USERNAME = '<user từ Connect>'
   $env:SUPABASE_DB_PASSWORD = Read-Host -Prompt 'Supabase database password' -MaskInput
   ```

   `SUPABASE_DB_PORT` mặc định là `5432`, `SUPABASE_DB_NAME` mặc định là `postgres`. Để xác minh chứng chỉ máy chủ, tải CA từ Database Settings, đặt `SUPABASE_DB_SSL_MODE=verify-full` và `SUPABASE_DB_SSL_ROOT_CERT` trỏ đến tệp CA. Profile mặc định yêu cầu TLS. [Cấu hình SSL của Supabase](https://supabase.com/docs/guides/database/connecting-to-postgres#ssl)

3. Dùng cấu hình JWT, Gemini và upload hiện có trong `src/main/resources/application.properties`. Với bản checkout mới, có thể đặt các biến môi trường Spring `JWT_SECRET`, `JWT_ACCESS_TOKEN_EXPIRATION`, `JWT_REFRESH_TOKEN_EXPIRATION`, `GEMINI_API_KEY` và `FILE_UPLOAD_DIR`. Hai giá trị thời hạn token tính bằng mili giây.
4. Khởi động backend bằng Java 21 khi sẵn sàng ghi vào database.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

Lần khởi động đầu, Hibernate mặc định dùng `update` để tạo schema `boardinghome` và các bảng ứng dụng. Khi đã quản lý thay đổi schema bằng migration, đặt `SUPABASE_DB_DDL_AUTO=validate` để backend kiểm tra schema khi khởi động. Schema `boardinghome` dùng riêng cho JDBC. Nếu chỉ dùng JDBC, có thể tắt Data API trong dashboard hoặc giữ schema ứng dụng ngoài danh sách schema công khai. [Bảo mật Data API](https://supabase.com/docs/guides/api/securing-your-api)

Profile này chuẩn bị schema PostgreSQL mới. Nếu cần chuyển các bản ghi hiện có từ MariaDB, việc nhập dữ liệu cần thực hiện riêng để giữ ID, khóa ngoại, mật khẩu đã băm và đặt lại bộ đếm ID. Nếu dùng danh mục mẫu, chỉ bật `APP_SEED_VIETNAM_RENTALS=true` sau khi xác nhận đang kết nối đúng database. Các ảnh upload cục bộ cần chuyển riêng khi triển khai sang máy khác.
