# Quy ước dự án (Project Conventions)

Tài liệu này áp dụng cho mã nguồn mới và phần mã được sửa trong Fashion AI Commerce. Khi cần bổ sung hoặc thay đổi quy ước, cập nhật tài liệu cùng pull request liên quan.

## 1. Chung (General)

Áp dụng các quy ước chung cho cả Vue và Java. Xem mục 2 hoặc 3 để biết quy tắc của từng phần.

### 1.1 Đặt tên và ngôn ngữ trong mã nguồn (Naming and Language in Source Code)

- Dùng tiếng Anh cho tên trong code. Giữ cùng thuật ngữ ở frontend, backend và API, chẳng hạn `productId` cho mã định danh sản phẩm.
- Dùng `camelCase` cho biến và hàm. Đặt tên biến theo dữ liệu, ví dụ `selectedProduct`. Bắt đầu tên hàm bằng động từ, ví dụ `getProductById()`.
- Dùng tên rõ nghĩa cho boolean, ví dụ `isLoading`, `hasError` và `canSubmit`. Dùng số nhiều cho tập hợp như `products` và số ít cho từng phần tử như `product`.
- Dùng `UPPER_SNAKE_CASE` cho hằng số có ý nghĩa nghiệp vụ hoặc cấu hình dùng chung, ví dụ `MAX_PRODUCT_NAME_LENGTH`. Biến cục bộ khai báo bằng `const` trong JavaScript vẫn dùng `camelCase`.

### 1.2 Tổ chức mã và định dạng (Code Organization and Formatting)

- Lưu mã nguồn và tài liệu bằng UTF-8. Thụt lề Vue và JavaScript bằng 2 dấu cách, Java bằng 4 dấu cách. Dùng LF cho các script shell.
- Giữ mỗi hàm hoặc module tập trung vào một nhiệm vụ rõ ràng. Ưu tiên tên dễ đọc. Dùng chú thích để giải thích lý do hoặc ràng buộc mà mã chưa thể hiện rõ.
- Dùng lại quy tắc chung ở một nơi khi nhiều phần cùng phụ thuộc vào nó. Giữ giới hạn nghiệp vụ, đường dẫn dùng lặp lại và giá trị mặc định có ý nghĩa dưới tên rõ ràng.
- Dọn import, biến và mã thử bị bỏ quên trong phần đang sửa. Tách thay đổi định dạng hàng loạt thành commit riêng khi cần.

### 1.3 Cấu hình môi trường và quản lý thông tin bí mật (Environment Configuration and Secrets Management)

- Dùng biến môi trường cho cấu hình thay đổi theo môi trường như địa chỉ API, cổng và thông tin kết nối cơ sở dữ liệu. Ghi tên biến và giá trị mẫu an toàn trong README hoặc `.env.example`.
- Giữ API key, mật khẩu và token ở cấu hình phía máy chủ hoặc môi trường cục bộ được Git bỏ qua. Dùng dữ liệu giả trong ví dụ và test.
- Chỉ đặt giá trị công khai, như URL gốc API, trong biến `VITE_*`. Vite đưa các biến này vào mã phía trình duyệt. [Tài liệu biến môi trường Vite](https://vite.dev/guide/env-and-mode)

### 1.4 Quy trình Git (Git Workflow)

Tạo nhánh từ `main` đã cập nhật cho công việc mới. Khi thay đổi cần review, đẩy nhánh và mở pull request vào `main`.

#### 1.4.1 Đặt tên nhánh (Branch Naming)

- Dùng dạng `<loại>/<mô-tả-ngắn>` viết thường, ngăn từ bằng dấu gạch ngang. Ví dụ `feat/product-card`, `fix/product-price` và `docs/project-conventions`.
- Dùng `feat` cho tính năng, `fix` cho sửa lỗi, `refactor` cho tái cấu trúc, `docs` cho tài liệu và `chore` cho công việc bảo trì hoặc cấu hình.

#### 1.4.2 Phạm vi thay đổi trong một commit (Scope of Changes per Commit)

- Mỗi commit giải quyết một việc. Khi một tính năng cần thay đổi cả Vue và Java, có thể đưa các thay đổi cùng hợp đồng API vào một commit.
- Thêm file theo phạm vi công việc, ví dụ `git add -- frontend/` hoặc `git add -- backend/`. Xem `git status --short` và `git diff --cached` trước khi commit.
- Giữ mã nguồn, cấu hình dùng chung và lockfile cần thiết trong Git. Đặt thư mục phụ thuộc, kết quả build, bí mật và repo thử nghiệm cục bộ vào danh sách bỏ qua phù hợp.

#### 1.4.3 Định dạng thông điệp commit (Commit Message Format)

Dùng Conventional Commits với mẫu `type(scope): description`. Ưu tiên scope `frontend`, `backend` hoặc `repo`, tùy phần thực sự thay đổi. Dùng câu tiếng Anh ngắn, bắt đầu bằng động từ. [Đặc tả Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/)

```text
feat(frontend): add product card
fix(backend): reject negative product prices
refactor(frontend): extract cart state into a composable
test(backend): cover product not found response
docs(repo): document project conventions
chore(frontend): configure pre-commit checks
```

#### 1.4.4 Pull request và review mã (Pull Requests and Code Review)

- Mô tả vấn đề, thay đổi chính và cách kiểm tra. Kèm ảnh khi giao diện thay đổi và nêu tác động nếu sửa hợp đồng API, cấu hình hoặc schema.
- Khi review, ưu tiên lỗi chức năng, ranh giới giữa các tầng và khả năng kiểm thử. Ghi rõ điểm cần sửa trước khi gộp và góp ý có thể làm sau.

### 1.5 Kiểm tra chất lượng trước khi gộp mã (Pre-Merge Quality Checks)

| Phạm vi thay đổi | Kiểm tra |
| --- | --- |
| Frontend | Chạy `npm.cmd run build` trong `frontend/` và thử luồng người dùng vừa thay đổi. |
| Backend | Chạy `.\mvnw.cmd verify` trong `backend/` với JDK tương thích. |
| Hợp đồng API dùng chung | Chạy cả hai kiểm tra và thử yêu cầu, phản hồi theo hợp đồng mới. |
| Tài liệu | Kiểm tra đường dẫn, lệnh và ví dụ có khớp dự án. |

Hook Husky hiện tại kiểm tra build frontend trước commit. Việc kiểm tra backend dùng Maven. Khi thêm lint hoặc test frontend vào `package.json`, đưa các lệnh đó vào bước kiểm tra tương ứng.

## 2. Giao diện (Frontend)

Frontend dùng Vue 3, Vite và JavaScript. Đặt quy ước dành cho giao diện trong mục này.

### 2.1 Cấu trúc thư mục và quy tắc import (Directory Structure and Import Rules)

| Thư mục hoặc file trong `frontend/src/` | Vai trò |
| --- | --- |
| `main.js`, `App.vue` | Khởi động ứng dụng, đăng ký plugin và ghép giao diện gốc. |
| `pages/`, `router/`, `layouts/` | Màn hình, ánh xạ URL và khung dùng chung. |
| `components/base/`, `components/features/` | Component dùng chung và component theo tính năng. |
| `composables/`, `stores/` | Logic Vue có thể tái sử dụng và trạng thái dùng chung. |
| `services/`, `schemas/` | Gọi API và kiểm tra cấu trúc dữ liệu khi cần. |
| `i18n/`, `styles/`, `assets/` | Bản dịch, CSS toàn cục và tài nguyên được import vào ứng dụng. |
| `lib/`, `utils/`, `constants/` | Cấu hình thư viện, hàm tiện ích thuần và hằng số dùng chung. |

Dùng `@/` khi import giữa các nhóm trong `src/`, ví dụ `@/services/product-service.js`. Dùng đường dẫn tương đối ngắn cho file cạnh nhau. Component `base` chỉ phụ thuộc vào giao diện và hàm dùng chung, để có thể dùng trong nhiều tính năng.

### 2.2 Đặt tên file, component và composable (File, Component, and Composable Naming)

- Đặt tên component bằng `PascalCase.vue` và dùng tên nhiều từ, chẳng hạn `ProductCard.vue` và `BaseButton.vue`. Dùng hậu tố `Page` cho màn hình và `Layout` cho khung trang.
- Đặt tên file JavaScript thông thường bằng `kebab-case.js`, ví dụ `product-service.js` và `use-product-list.js`. Hàm composable bắt đầu bằng `use`, ví dụ `useProductList()`. [Tài liệu Vue về composables](https://vuejs.org/guide/reusability/composables.html)

### 2.3 Component Vue (Vue Components)

Dùng Single-File Component với `<script setup>` và `<template>`. Viết biểu thức ngắn trong template. Đặt giá trị tính từ dữ liệu vào `computed` và xử lý sự kiện trong hàm có tên rõ ràng.

#### 2.3.1 Props, sự kiện và slot (Props, Events, and Slots)

- Khai báo props bằng `defineProps()` và sự kiện bằng `defineEmits()`. Dùng props để nhận dữ liệu, rồi emit sự kiện khi component cha cần cập nhật dữ liệu đó.
- Dùng tên sự kiện dạng `kebab-case` như `add-to-cart`. Với component có `v-model`, dùng hợp đồng model của Vue.
- Dùng slot khi component cha cần cung cấp nội dung hiển thị. Đặt tên slot theo vai trò như `header` hoặc `actions`.

#### 2.3.2 Trạng thái cục bộ và logic dùng lại (Local State and Reusable Logic)

- Đặt dữ liệu chỉ phục vụ một component trong component đó bằng `ref` hoặc `reactive`. Dùng `computed` cho dữ liệu suy ra, ví dụ tổng số lượng trong giỏ.
- Tách composable khi logic có trạng thái được dùng ở nhiều nơi hoặc đủ độc lập để cần kiểm thử riêng. Dọn timer, listener và yêu cầu còn treo khi component bị hủy nếu chúng thuộc về component đó.

### 2.4 Định tuyến, layout và trạng thái dùng chung (Routing, Layouts, and Shared State)

- Khi dùng Vue Router, khai báo route trong `router/` và đặt tên dễ nhận biết, ví dụ `product-detail`. Đặt màn hình được route render trong `pages/`.
- Đặt header, footer hoặc khung trang được nhiều màn hình dùng lại trong `layouts/`.
- Khi nhiều trang thực sự dùng chung trạng thái như giỏ hàng, dùng store theo nghiệp vụ trong `stores/`. Giữ trạng thái riêng của một biểu mẫu tại màn hình hoặc component chứa biểu mẫu.

### 2.5 Gọi API và xử lý trạng thái tải, lỗi (API Calls, Loading States, and Error Handling)

- Đặt hàm gọi HTTP trong `services/` và đặt tên theo hành động, ví dụ `getProductById(productId)`. Gom xử lý URL gốc và cơ chế HTTP dùng chung khi có nhiều API.
- Với màn hình dùng dữ liệu từ API, thể hiện rõ đang tải, tải xong, dữ liệu rỗng và lỗi. Khi gửi biểu mẫu, khóa thao tác gửi trong lúc yêu cầu đang xử lý để tránh gửi trùng.
- Dùng mã lỗi ổn định từ backend để chọn thông báo phù hợp. Có một thông báo dự phòng bằng i18n cho lỗi chưa có bản dịch hoặc lỗi kết nối.

### 2.6 Biểu mẫu và kiểm tra dữ liệu (Forms and Validation)

- Kiểm tra dữ liệu tại giao diện để người dùng biết cần sửa trường nào. Dùng `schemas/` cho quy tắc được tái sử dụng hoặc cho biểu mẫu có cấu trúc phức tạp.
- Khi backend trả lỗi, gắn lỗi vào trường tương ứng nếu xác định được. Giữ dữ liệu đã nhập để người dùng sửa rồi gửi lại. Backend thực hiện kiểm tra cuối cùng trước khi ghi dữ liệu.

### 2.7 Văn bản giao diện và i18n (UI Copy and Internationalization)

- Đặt tiêu đề, nhãn nút, placeholder, thông báo lỗi và nhãn trợ năng trong `src/i18n/locales/`. Dùng key có tên nhóm và ý nghĩa rõ, ví dụ `product.addToCart`.
- Dùng `t('product.addToCart')` trong component. Với câu chứa giá trị thay đổi, truyền tham số cho bản dịch để mỗi ngôn ngữ có thể sắp xếp câu tự nhiên.
- Lấy tên, giá và mô tả sản phẩm từ dữ liệu. Định dạng giá và ngày theo locale tại nơi hiển thị. Khi bổ sung locale, kiểm tra bộ key ở các file ngôn ngữ có khớp nhau.

### 2.8 CSS, biến giao diện và khả năng truy cập (CSS, Theme Variables, and Accessibility)

- Đặt CSS toàn cục và biến dùng chung trong `src/styles/`. Đặt tên biến theo vai trò, ví dụ `--color-text` và `--color-primary`. Dùng CSS theo phạm vi component cho các kiểu riêng.
- Dùng phần tử HTML đúng chức năng. Nút thao tác dùng `button`, liên kết điều hướng dùng `a` hoặc `RouterLink`, và ô nhập có nhãn rõ ràng.
- Giữ trạng thái focus nhìn thấy được, kiểm tra thao tác bằng bàn phím và bảo đảm bố cục đọc được ở màn hình nhỏ. Dùng văn bản hoặc biểu tượng có nhãn để truyền đạt lỗi bên cạnh màu sắc.

### 2.9 Định dạng, lint, kiểm thử và build (Formatting, Linting, Testing, and Builds)

- Dùng 2 dấu cách, nháy đơn trong JavaScript và theo cách viết import hiện tại khi sửa file. Nếu cấu hình formatter được thêm sau, dùng cấu hình chung của dự án.
- Chạy `npm.cmd run build` trước khi gộp thay đổi frontend. Dùng các script lint và test khi chúng đã được cấu hình trong [package.json](../frontend/package.json).
- Ưu tiên kiểm thử hành vi người dùng nhìn thấy. Với biểu mẫu hoặc API mới, kiểm tra ít nhất luồng thành công và lỗi điển hình liên quan đến thay đổi.

## 3. Máy chủ (Backend)

Backend dùng Java, Spring Boot và Maven Wrapper. Package gốc là `com.fashionaicommerce.backend`.

### 3.1 Cấu trúc package và hướng phụ thuộc giữa các tầng (Package Structure and Dependency Direction)

| Tầng | Trách nhiệm và hướng phụ thuộc |
| --- | --- |
| `domain` | Mô hình và quy tắc nghiệp vụ thuần Java. Khai báo interface repository mà nghiệp vụ cần. |
| `application` | Use case, DTO và điều phối nghiệp vụ. Phụ thuộc vào `domain` và hợp đồng repository. |
| `infrastructure` | Cấu hình Spring và adapter cho cơ sở dữ liệu hoặc hệ thống ngoài. Triển khai các hợp đồng mà tầng trong khai báo. |
| `presentation` | Controller, payload và ánh xạ lỗi sang HTTP. Gọi use case và chuyển kết quả sang response. |
| `shared` | Kiểu hoặc hàm dùng bởi nhiều phần, có trách nhiệm và phạm vi rõ ràng. |

Ví dụ, `ProductService` nhận `ProductRepository` qua constructor. Spring nối hợp đồng đó với `ProductPersistenceAdapter` ở tầng hạ tầng.

### 3.2 Đặt tên class, interface, record và phương thức (Class, Interface, Record, and Method Naming)

- Dùng `PascalCase` cho class, interface, enum và record. Tên file Java trùng tên kiểu cấp cao nhất. Dùng chữ thường cho package, ví dụ `domain.repository`.
- Đặt tên theo vai trò như `ProductController`, `CreateProductUseCase`, `ProductRepository` và `ProductPersistenceAdapter`. Tên interface mô tả hợp đồng, ví dụ `ProductRepository`.
- Dùng `camelCase` cho thuộc tính, biến và phương thức. Dùng `UPPER_SNAKE_CASE` cho hằng số và giá trị enum. [Quy ước đặt tên Java](https://google.github.io/styleguide/javaguide.html#s5-naming)

### 3.3 Domain, use case và application service (Domain Model, Use Cases, and Application Services)

- Kiểm tra điều kiện nghiệp vụ cần đúng ở mọi luồng trong domain. Ví dụ, `Product` xác nhận tên hợp lệ và giá phù hợp trước khi đối tượng được lưu.
- Use case biểu thị một hành động cụ thể, ví dụ `CreateProductUseCase`. Application service điều phối hành động và truy cập dữ liệu thông qua interface.
- Dùng constructor injection cho phụ thuộc bắt buộc. Khi một use case cần thay đổi dữ liệu qua nhiều thao tác, xác định ranh giới giao dịch cho toàn bộ hành động.

### 3.4 Controller, DTO và hợp đồng HTTP (Controllers, DTOs, and HTTP Contracts)

- Đặt đường dẫn theo tài nguyên, ví dụ `POST /api/products` để tạo và `GET /api/products/{id}` để đọc. Dùng mã trạng thái phù hợp như `201` khi tạo thành công và `404` khi tài nguyên không tồn tại.
- Dùng payload HTTP trong `presentation/payload/` cho dữ liệu đầu vào và đầu ra. Chuyển request sang command hoặc DTO của use case. Controller trả response dành cho client.
- Giữ tên trường JSON ở `camelCase`. Khi sửa đường dẫn, trường hoặc mã lỗi mà frontend dùng, cập nhật cả bên gọi và cách kiểm thử hợp đồng.

### 3.5 Kiểm tra dữ liệu và xử lý ngoại lệ (Validation and Exception Handling)

- Kiểm tra định dạng đầu vào tại biên HTTP và giữ các điều kiện nghiệp vụ trong domain. Trả `400` cho dữ liệu không hợp lệ và `404` cho tài nguyên không tìm thấy.
- Dùng ngoại lệ có tên theo tình huống, ví dụ `ProductNotFoundException`. Tập trung ánh xạ lỗi đã biết tại `@RestControllerAdvice`.
- Với lỗi bất ngờ, giữ chi tiết kỹ thuật trong log phía máy chủ và trả thông báo an toàn phía client.

### 3.6 Mã lỗi, thông báo và ResourceBundle (Error Codes, Messages, and Resource Bundles)

- Dùng cấu trúc lỗi hiện tại gồm `code` và `message`. Giữ `code` ổn định, ví dụ `product.not-found`. Client dựa vào `code` để xử lý.
- Đặt thông báo cho người dùng trong `src/main/resources/text/messages.properties` và `messages_vi.properties`. Dùng `MessageSource` và locale của yêu cầu để tạo nội dung. Client có thể gửi `Accept-Language: vi`.
- Thêm bản dịch tương ứng khi thêm mã lỗi dành cho người dùng. Dùng tham số của message để chèn dữ liệu như ID sản phẩm.

### 3.7 JPA entity, repository và persistence adapter (JPA Entities, Repositories, and Persistence Adapters)

- Đặt annotation JPA trong `infrastructure/persistence/entity/`. Đặt repository của Spring Data trong `infrastructure/persistence/repository/`.
- Adapter triển khai repository của domain và chuyển đổi giữa domain model với JPA entity. Dùng hợp đồng domain trong use case và payload HTTP ở lớp controller.
- Giữ kiểu dữ liệu và ràng buộc trong JPA, quy tắc nghiệp vụ và migration nhất quán. Với giá tiền, dùng `BigDecimal` và kiểu cột thập phân phù hợp.

### 3.8 Migration cơ sở dữ liệu bằng Flyway (Database Migrations with Flyway)

- Đặt SQL trong `src/main/resources/db/migration/`. Dùng mẫu `V<số>__<mô_tả>.sql`, ví dụ `V2__add_product_status.sql`, với số phiên bản duy nhất và tăng dần.
- Giữ nguyên migration đã áp dụng ở môi trường dùng chung. Tạo migration mới cho thay đổi tiếp theo để giữ đúng lịch sử và checksum. [Tài liệu migration Flyway](https://documentation.red-gate.com/flyway/flyway-concepts/migrations/versioned-migrations)
- Dùng Flyway để thay đổi schema. Giữ Hibernate ở chế độ `ddl-auto: validate` để kiểm tra entity khớp với schema khi khởi động.

### 3.9 Cấu hình Spring Boot và ghi log (Spring Boot Configuration and Logging)

- Đặt giá trị mặc định an toàn cho phát triển cục bộ trong `application.yml`. Dùng biến môi trường hoặc Spring profile cho cấu hình thay đổi theo môi trường.
- Dùng SLF4J để ghi log có ngữ cảnh, chẳng hạn mã lỗi hoặc ID tài nguyên khi cần. Giữ token, mật khẩu và dữ liệu cá nhân ở ngoài log.
- Chọn mức log theo mục đích. Dùng `DEBUG` cho chẩn đoán, `INFO` cho sự kiện vận hành đáng chú ý và `WARN` hoặc `ERROR` cho lỗi cần theo dõi.

### 3.10 Unit test, kiểm thử tích hợp và build (Unit Tests, Integration Tests, and Builds)

- Đặt test trong `src/test/java/` theo package tương ứng. Dùng unit test cho domain và use case, với test double cho repository khi cần.
- Dùng kiểm thử tích hợp cho hợp đồng HTTP, chuyển đổi JPA và migration. Với hành vi mới hoặc lỗi được sửa, thêm test phù hợp để kiểm tra trường hợp quan trọng.
- Chạy `.\mvnw.cmd verify` trước khi gộp thay đổi backend. Xem [hướng dẫn chạy backend](../backend/README.md) để biết cấu hình JDK và cách khởi động cục bộ.
 