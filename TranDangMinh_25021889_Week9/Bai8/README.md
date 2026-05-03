# Bai8 - Đóng gói sản phẩm thực thi

## Cấu hình maven-jar-plugin

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-jar-plugin</artifactId>
    <version>3.3.0</version>
    <configuration>
        <archive>
            <manifest>
                <mainClass>com.lab.ShippingApp</mainClass>
            </manifest>
        </archive>
        <finalName>shipping-calculator</finalName>
    </configuration>
</plugin>
```

## Các lệnh

```bash
# Build
mvn clean package

# Chạy JAR
java -jar target/shipping-calculator.jar
```

## Ý nghĩa thư mục target và pha package

**Thư mục `target/`**: Thư mục output mặc định của Maven, chứa toàn bộ kết quả build:
- `target/classes/` – bytecode đã compile
- `target/test-classes/` – bytecode test
- `target/*.jar` – file JAR đóng gói
- `target/surefire-reports/` – kết quả test

**Pha `package`**: Pha thứ 5 trong Maven build lifecycle:
```
validate → compile → test → package → verify → install → deploy
```
Pha `package` lấy bytecode đã compile và đóng gói thành `.jar` (hoặc `.war`, `.ear` tùy `<packaging>`).
