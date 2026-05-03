# Bai1 - Quản lý Dependency với Maven

## Các dependency đã thêm

| Dependency | Phiên bản | Mục đích |
|---|---|---|
| logback-classic | 1.4.11 | Structured logging, thay thế System.out.println |
| hibernate-core | 6.2.0.Final | ORM, hỗ trợ lưu trữ dữ liệu |
| junit-jupiter | 5.9.2 | Unit testing (duy nhất) |

## Các xung đột và giải pháp

### Xung đột 1: SLF4J version
- **Vấn đề**: Logback 1.4.11 yêu cầu slf4j-api **2.x**, nhưng Hibernate và các thư viện khác có thể kéo vào slf4j-api **1.x** qua transitive dependencies.
- **Giải pháp**: Dùng `<dependencyManagement>` để pin `slf4j-api` sang `2.0.9`, đảm bảo toàn bộ project dùng cùng một phiên bản.

### Xung đột 2: JUnit cũ vs mới
- **Vấn đề**: Nếu còn giữ JUnit 4 trong pom.xml cũ, sẽ có hai engine test chạy song song, gây nhầm lẫn.
- **Giải pháp**: Chỉ giữ `junit-jupiter` 5.9.2 với scope `test`. Nâng Surefire lên **3.1.2** để nhận diện đúng JUnit 5.

### Xung đột 3: jboss-logging
- **Vấn đề**: Hibernate kéo vào `jboss-logging` với phiên bản có thể không tương thích.
- **Giải pháp**: Khai báo tường minh `jboss-logging 3.5.3.Final` để Maven dùng phiên bản ổn định nhất.

## Chạy
```bash
mvn clean test
```
