# Backend Java

Spring Boot 4.1, Java 21 và Maven. Từ thư mục gốc dự án, chạy trong PowerShell:

```powershell
cd backend
$env:JAVA_HOME = Join-Path $env:USERPROFILE '.jdks/openjdk-26.0.1'
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

Dòng `JAVA_HOME` dùng đường dẫn JDK đã có trên máy hiện tại. Trên máy khác, dùng đường dẫn JDK tương thích đã cài. Maven Wrapper tải phiên bản Maven của dự án trong lần chạy đầu.

## Cấu trúc

```text
src/
├── main/
│   ├── java/com/fashionaicommerce/backend/
│   │   ├── Application.java
│   │   ├── shared/           Kiểu dùng chung khi có nhu cầu
│   │   ├── domain/           Product và hợp đồng ProductRepository
│   │   ├── application/      DTO, use case và ProductService
│   │   ├── infrastructure/   Cấu hình bean, JPA entity, repository và adapter
│   │   └── presentation/     Controller, HTTP payload và xử lý lỗi
│   └── resources/
│       ├── application.yml
│       ├── text/             Thông báo tiếng Anh mặc định và tiếng Việt
│       └── db/migration/     SQL version hóa bằng Flyway
└── test/java/                Unit test và kiểm thử tích hợp HTTP
```

Controller gọi interface use case. Use case làm việc với `ProductRepository` ở tầng domain. Adapter JPA triển khai interface đó và chuyển đổi giữa domain model và JPA entity.

H2 chạy trong bộ nhớ. Flyway tạo bảng khi ứng dụng khởi động và dữ liệu sẽ mất khi tiến trình dừng.

Mở thư mục `backend/` trong VS Code để thấy đề xuất cài SonarQube for IDE, tên cũ là SonarLint.

## Thử API sản phẩm

Spring Boot lắng nghe ở `http://127.0.0.1:8081`. Giữ cửa sổ đang chạy ứng dụng, rồi mở PowerShell thứ hai:

```powershell
$product = Invoke-RestMethod -Method Post -Uri 'http://127.0.0.1:8081/api/products' `
  -ContentType 'application/json' -Body (@{ name = 'Jacket'; price = 159000 } | ConvertTo-Json)
Invoke-RestMethod -Uri "http://127.0.0.1:8081/api/products/$($product.id)"
```

Gửi header `Accept-Language: vi` nếu muốn nhận thông báo lỗi bằng tiếng Việt.
