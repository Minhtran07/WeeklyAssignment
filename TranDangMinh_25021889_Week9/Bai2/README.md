# Bai2 - Code Quality với Checkstyle

## Tích hợp
- **Checkstyle 10.12.3** với **Google Java Style** (`google_checks.xml`)
- **SLF4J + Logback 1.4.11** để structured logging
- Checkstyle chạy tự động ở phase `validate`

## Chạy Checkstyle
```bash
mvn checkstyle:check   # chỉ kiểm tra
mvn validate           # kiểm tra trong build lifecycle
mvn clean test         # build + test đầy đủ
```

## Lý do chọn logging levels

| Level | Khi nào dùng | Ví dụ |
|---|---|---|
| INFO | Sự kiện nghiệp vụ quan trọng, mốc trạng thái | Tài khoản tạo thành công, tiền đã nạp |
| ERROR | Lỗi không thể phục hồi, vi phạm quy tắc nghiệp vụ | Số tiền âm, tài khoản không tồn tại |

**Không dùng DEBUG trong production** vì quá nhiều noise.  
**Dùng parameterized logging** (`{}`) thay vì nối chuỗi để tránh chi phí format khi level bị tắt.
