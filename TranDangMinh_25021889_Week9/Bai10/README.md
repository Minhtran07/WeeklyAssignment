# Bai10 - The Broken Pipeline

## Ba lỗi trong dự án gốc

---

### Lỗi 1: `pom.xml` - Phiên bản dependency không tồn tại
**File**: `pom.xml`, dòng 18  
**Log từ GitHub Actions**:
```
[ERROR] Failed to execute goal ... on project shipping-app:
Could not resolve dependencies:
  Could not find artifact ch.qos.logback:logback-classic:jar:9.9.9
  in central (https://repo.maven.apache.org/maven2)
```
**Nguyên nhân**: Phiên bản `9.9.9` không tồn tại trên Maven Central. Maven không thể tải dependency → build fail ngay ở pha `resolve`.  
**Sửa**: Đổi `<version>9.9.9</version>` → `<version>1.4.11</version>`

---

### Lỗi 2: `pom.xml` - Surefire quá cũ không hỗ trợ JUnit 5
**File**: `pom.xml`, dòng 28  
**Log từ GitHub Actions**:
```
[INFO] Tests run: 0, Failures: 0, Errors: 0, Skipped: 0
```
(Không có lỗi đỏ nhưng 0 test chạy → JUnit 5 test bị bỏ qua hoàn toàn)  
**Nguyên nhân**: `maven-surefire-plugin 2.12.4` chỉ nhận diện JUnit 4. JUnit 5 cần `3.x+`.  
**Sửa**: Nâng từ `2.12.4` → `3.1.2`

---

### Lỗi 3: `.github/workflows/ci.yml` - Thiếu bước checkout
**File**: `.github/workflows/ci.yml`  
**Log từ GitHub Actions**:
```
[ERROR] The goal you specified requires a project to execute
  but there is no POM in this directory ...
  Please verify you invoked Maven from the correct directory.
```
**Nguyên nhân**: Workflow bỏ qua bước `actions/checkout`, nên runner GitHub không có source code. Maven chạy trong thư mục rỗng → không tìm thấy `pom.xml`.  
**Sửa**: Thêm bước `uses: actions/checkout@v4` trước `setup-java`

---

## Lỗi thứ 4 (tự tạo): sai encoding gây compile fail

**Mô tả**: Thêm vào `ShippingCalculator.java` một ký tự Unicode đặc biệt trong string nhưng không khai báo `<project.build.sourceEncoding>` trong `pom.xml`.

**Code lỗi thêm vào**:
```java
// Dòng thêm vào không có encoding declaration
String notice = "Phí vận chuyển: ₫";  // ký tự ₫ = U+20AB
```

**Log GitHub Actions**:
```
[ERROR] ShippingCalculator.java: unmappable character (0xE2) for encoding Cp1252
[ERROR] 1 error
```

**Nguyên nhân**: Runner Windows dùng encoding `Cp1252` mặc định. Ký tự `₫` (UTF-8) không có trong Cp1252 → compile error.

**Sửa**: Thêm vào `pom.xml`:
```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

---

## File tham khảo
- `pom.xml` — file gốc có lỗi
- `pom_fixed.xml` — file đã sửa (đổi tên thành pom.xml khi hoàn thành)
- `.github/workflows/ci.yml` — workflow gốc có lỗi
- `.github/workflows/ci_fixed.yml` — workflow đã sửa
