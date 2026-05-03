# Bai9 - Triển khai Logging chuyên nghiệp

## Yêu cầu và giải pháp

### Loại bỏ System.out.println
```java
// ❌ TRƯỚC
System.out.println("Processing order: " + orderId);

// ✅ SAU
logger.info("Processing order: id={}, product={}", orderId, product);
```

### Logging levels
| Level | Khi dùng |
|---|---|
| INFO | Mốc nghiệp vụ: đơn hàng tạo, hoàn thành, hủy |
| ERROR | Vi phạm quy tắc: số lượng âm, giá không hợp lệ |

### Parameterized Logging
```java
// ✅ ĐÚNG - {} chỉ được format khi INFO đang bật
logger.info("Order {} completed. Total: {} VND", orderId, total);

// ❌ SAI - string concat luôn chạy dù INFO tắt
logger.info("Order " + orderId + " completed. Total: " + total + " VND");
```

### FileAppender (logback.xml)
- Log vào `logs/application.log`
- Tự động xoay vòng theo ngày
- Giữ 7 ngày gần nhất

## Kiểm tra log sau mvn test
```bash
mvn clean test
cat logs/application.log
```
Output mẫu:
```
2026-04-23 14:30:01 [main] INFO  com.lab.OrderService - Processing order: id=ORD001, product=Laptop, qty=2, price=1.5E7
2026-04-23 14:30:01 [main] INFO  com.lab.OrderService - Order ORD001 completed. Total: 3.0E7 VND
```
