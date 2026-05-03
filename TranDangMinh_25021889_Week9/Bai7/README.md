# Bai7 - Automated Code Review via Pull Request

## Workflow hoạt động
1. **build-and-test**: Chạy `mvn clean test` - fail sẽ block merge
2. **checkstyle-review**: Dùng `dbelyaev/action-checkstyle` để comment inline vào PR
3. **checkstyle-gate**: Chạy `mvn checkstyle:check` - fail nếu có vi phạm

## Cấu hình Branch Protection
Trên GitHub: Settings → Branches → Branch protection rules → Add rule:
- Branch: `main`
- ✅ Require status checks to pass before merging
  - Thêm: `build-and-test`, `checkstyle-gate`
- ✅ Require branches to be up to date before merging

## Kiểm chứng
1. Tạo branch mới, thêm code vi phạm Checkstyle (ví dụ: tên biến viết hoa)
2. Tạo PR vào `main`
3. Bot sẽ comment vào dòng vi phạm
4. Nút Merge bị khóa cho đến khi `checkstyle-gate` pass
5. Sửa lỗi → push → pipeline xanh → Merge được mở

## Ví dụ lỗi Checkstyle cố ý
```java
// ❌ Vi phạm: tên biến viết hoa (không theo camelCase)
int MyVariable = 10;

// ❌ Vi phạm: thiếu Javadoc
public class NoDoc {}
```
