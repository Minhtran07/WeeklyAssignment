// ============================================================
// BÀI 7: THE DISCOUNT INSPECTOR – Test class
// ============================================================
//
// Câu 1 – Lớp tương đương (EP) cho price:
//   EC1: price < 0      → IllegalArgumentException
//   EC2: 0 <= price < 100
//   EC3: price >= 100
//
// Câu 2 – Bảng test case EP:
//   TC01 | price âm              | -1      | GUEST  | IllegalArgumentException
//   TC02 | GUEST, price thấp     | 50      | GUEST  | 0.0
//   TC03 | GUEST, price cao      | 150     | GUEST  | 0.0
//   TC04 | MEMBER, price < 100   | 50      | MEMBER | 0.05
//   TC05 | MEMBER, price >= 100  | 150     | MEMBER | 0.10
//   TC06 | VIP, price < 100      | 50      | VIP    | 0.15
//   TC07 | VIP, price >= 100     | 150     | VIP    | 0.20
//   TC08 | memberType không hợp lệ | 50    | SILVER | IllegalArgumentException
//
// Câu 3 – BVA tại ranh giới price = 0 và price = 100:
//   Ranh giới 0:  min- = không có (âm → exception), min = 0, min+ = 0.001
//   Ranh giới 100: max- = 99.999, max = 100, max+ = 100.001
//   (Dùng MEMBER để test; VIP tương tự)
//   TC09 | price = 0       | MEMBER | 0.05
//   TC10 | price = 0.001   | MEMBER | 0.05
//   TC11 | price = 99.999  | MEMBER | 0.05
//   TC12 | price = 100     | MEMBER | 0.10
//   TC13 | price = 100.001 | MEMBER | 0.10
//
// Câu 4 – 2-way Combinatorial (price × memberType):
//   Giá trị đại diện price: LOW (50), HIGH (150)
//   Giá trị memberType: GUEST, MEMBER, VIP
//   Cần cover mọi cặp (2 × 3 = 6 cặp) → tối thiểu 6 test case
//   (TC02,TC03,TC04,TC05,TC06,TC07 ở trên đã đủ)
// ============================================================

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class DiscountCalculatorTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Bắt đầu chạy DiscountCalculatorTest ===");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("=== Kết thúc ===");
    }

    // --- EP: price âm ---
    @Test
    void tc01_negativePriceShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> DiscountCalculator.calculateDiscount(-1, "GUEST"));
    }

    // --- EP: GUEST ---
    @Test
    void tc02_guest_lowPrice_noDiscount() {
        assertEquals(0.0, DiscountCalculator.calculateDiscount(50, "GUEST"));
    }

    @Test
    void tc03_guest_highPrice_noDiscount() {
        assertEquals(0.0, DiscountCalculator.calculateDiscount(150, "GUEST"));
    }

    // --- EP: MEMBER ---
    @Test
    void tc04_member_lowPrice_5percent() {
        assertEquals(0.05, DiscountCalculator.calculateDiscount(50, "MEMBER"));
    }

    @Test
    void tc05_member_highPrice_10percent() {
        assertEquals(0.10, DiscountCalculator.calculateDiscount(150, "MEMBER"));
    }

    // --- EP: VIP ---
    @Test
    void tc06_vip_lowPrice_15percent() {
        assertEquals(0.15, DiscountCalculator.calculateDiscount(50, "VIP"));
    }

    @Test
    void tc07_vip_highPrice_20percent() {
        assertEquals(0.20, DiscountCalculator.calculateDiscount(150, "VIP"));
    }

    // --- EP: memberType không hợp lệ ---
    @Test
    void tc08_invalidMemberType_shouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> DiscountCalculator.calculateDiscount(50, "SILVER"));
    }

    // --- BVA: ranh giới price = 0 ---
    @Test
    void tc09_bva_priceZero() {
        assertEquals(0.05, DiscountCalculator.calculateDiscount(0, "MEMBER"));
    }

    @Test
    void tc10_bva_priceJustAboveZero() {
        assertEquals(0.05, DiscountCalculator.calculateDiscount(0.001, "MEMBER"));
    }

    // --- BVA: ranh giới price = 100 ---
    @Test
    void tc11_bva_priceJustBelow100() {
        assertEquals(0.05, DiscountCalculator.calculateDiscount(99.999, "MEMBER"));
    }

    @Test
    void tc12_bva_priceExactly100() {
        assertEquals(0.10, DiscountCalculator.calculateDiscount(100, "MEMBER"));
    }

    @Test
    void tc13_bva_priceJustAbove100() {
        assertEquals(0.10, DiscountCalculator.calculateDiscount(100.001, "MEMBER"));
    }
}
