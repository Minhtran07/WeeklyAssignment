// ============================================================
// BÀI 8: THE FIRST JUNIT – MathUtilsTest
// ============================================================
//
// Thiết kế test case max(int a, int b):
//   EP:
//     EC1: a > b  → trả về a
//     EC2: a = b  → trả về a (hoặc b, bằng nhau)
//     EC3: a < b  → trả về b
//   BVA tại Integer.MIN_VALUE và Integer.MAX_VALUE:
//     BV1: a = Integer.MAX_VALUE, b = Integer.MIN_VALUE → MAX_VALUE
//     BV2: a = Integer.MIN_VALUE, b = Integer.MAX_VALUE → MAX_VALUE
//     BV3: a = b = Integer.MAX_VALUE → MAX_VALUE
//     BV4: a = b = Integer.MIN_VALUE → MIN_VALUE
//
// Thiết kế test case divide(int a, int b):
//   EP:
//     EC1: b > 0  → kết quả dương/âm tuỳ a
//     EC2: b < 0  → kết quả âm/dương tuỳ a
//     EC3: b = 0  → IllegalArgumentException
//
// @BeforeAll phải là static vì JUnit 5 tạo một instance mới của class cho
// mỗi test method (theo lifecycle mặc định PER_METHOD). @BeforeAll cần chạy
// MỘT LẦN trước tất cả test mà không cần tạo instance → bắt buộc là static.
// ============================================================

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class MathUtilsTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Bắt đầu chạy MathUtilsTest ===");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("=== Kết thúc ===");
    }

    // ===== max() – EP =====
    @Test
    void max_ep_aGreaterThanB_returnsA() {
        assertEquals(10, MathUtils.max(10, 3));
    }

    @Test
    void max_ep_aEqualsB_returnsA() {
        assertEquals(5, MathUtils.max(5, 5));
    }

    @Test
    void max_ep_aLessThanB_returnsB() {
        assertEquals(7, MathUtils.max(2, 7));
    }

    // ===== max() – BVA =====
    @Test
    void max_bva_maxValueAndMinValue() {
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, Integer.MIN_VALUE));
    }

    @Test
    void max_bva_minValueAndMaxValue() {
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MIN_VALUE, Integer.MAX_VALUE));
    }

    @Test
    void max_bva_bothMaxValue() {
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, Integer.MAX_VALUE));
    }

    @Test
    void max_bva_bothMinValue() {
        assertEquals(Integer.MIN_VALUE, MathUtils.max(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    // ===== divide() – EP =====
    @Test
    void divide_ep_positiveB_returnsCorrectResult() {
        assertEquals(4, MathUtils.divide(12, 3));
    }

    @Test
    void divide_ep_negativeB_returnsCorrectResult() {
        assertEquals(-4, MathUtils.divide(12, -3));
    }

    @Test
    void divide_ep_bIsZero_throwsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> MathUtils.divide(10, 0));
        assertEquals("Divider must not be zero", ex.getMessage());
    }
}
