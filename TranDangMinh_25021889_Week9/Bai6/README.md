# Bai6 - CI/CD Pipeline Optimization & Caching

## Cách hoạt động của Maven Cache

```yaml
- uses: actions/setup-java@v4
  with:
    java-version: '17'
    distribution: 'temurin'
    cache: 'maven'     # ← dòng này kích hoạt cache
```

`setup-java` tự động:
1. Tạo cache key từ hash của tất cả `pom.xml` trong repo
2. **Lần 1 (cache miss)**: tải dependency từ Maven Central, lưu vào `~/.m2/repository`
3. **Lần 2+ (cache hit)**: restore từ cache, bỏ qua bước tải → **tiết kiệm 30-90 giây**

## Cách kiểm chứng cache trong log

Trong GitHub Actions log, tìm bước "Set up JDK 17":
```
# Cache HIT:
Restored cache from key: setup-java-Linux-java-temurin-17-pom-<hash>

# Cache MISS:
Cache not found for key: setup-java-Linux-java-temurin-17-pom-<hash>
```

Và ở bước `mvn clean verify`:
```
# Cache hit → không có dòng "Downloading from central:"
# Cache miss → có nhiều dòng "Downloading from central: ..."
```

## So sánh thời gian (ví dụ thực tế)
| Lần chạy | Cache | Thời gian |
|---|---|---|
| Lần 1 | Miss | ~90s |
| Lần 2 | Hit | ~25s |
