// ============================================================
// BÀI 10: THE BANK ACCOUNT TESTER – BankAccountTest
// ============================================================
//
// Thiết kế EP và BVA cho deposit(double amount):
//   EP:
//     EC1: amount <= 0  → IllegalArgumentException
//     EC2: amount > 0   → balance tăng đúng
//   BVA:
//     BV1: amount = 0       → exception  (biên dưới không hợp lệ)
//     BV2: amount = 0.001   → hợp lệ, balance tăng
//     BV3: amount rất lớn   → hợp lệ
//
// Thiết kế EP và BVA cho withdraw(double amount):
//   EP:
//     EC1: amount <= 0           → IllegalArgumentException
//     EC2: 0 < amount <= balance → rút thành công, trả true
//     EC3: amount > balance      → rút thất bại, trả false
//   BVA:
//     BV1: amount = 0         → exception
//     BV2: amount = 0.001     → rút thành công (nếu balance đủ)
//     BV3: amount = balance   → rút đúng bằng, trả true, balance = 0
//     BV4: amount = balance+1 → rút thất bại
// ============================================================

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class BankAccountTest {

    // Số dư ban đầu 500 trước mỗi test
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC001", "Tran Dang Minh", 500.0);
    }

    // ===== deposit – EP =====
    @Test
    void deposit_ep_zeroAmount_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    void deposit_ep_negativeAmount_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
    }

    @Test
    void deposit_ep_positiveAmount_balanceIncreases() {
        account.deposit(200);
        assertEquals(700.0, account.getBalance(), 1e-9);
    }

    // ===== deposit – BVA =====
    @Test
    void deposit_bva_justAboveZero_succeeds() {
        account.deposit(0.001);
        assertEquals(500.001, account.getBalance(), 1e-9);
    }

    @Test
    void deposit_bva_veryLargeAmount_succeeds() {
        account.deposit(Double.MAX_VALUE / 2);
        assertTrue(account.getBalance() > 500);
    }

    // ===== withdraw – EP =====
    @Test
    void withdraw_ep_zeroAmount_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
    }

    @Test
    void withdraw_ep_negativeAmount_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-50));
    }

    @Test
    void withdraw_ep_amountWithinBalance_returnsTrue() {
        assertTrue(account.withdraw(200));
        assertEquals(300.0, account.getBalance(), 1e-9);
    }

    @Test
    void withdraw_ep_amountExceedsBalance_returnsFalse() {
        assertFalse(account.withdraw(600));
        assertEquals(500.0, account.getBalance(), 1e-9); // balance không đổi
    }

    // ===== withdraw – BVA =====
    @Test
    void withdraw_bva_justAboveZero_succeeds() {
        assertTrue(account.withdraw(0.001));
        assertEquals(499.999, account.getBalance(), 1e-9);
    }

    @Test
    void withdraw_bva_exactlyBalance_returnsTrue_zeroBalance() {
        assertTrue(account.withdraw(500.0));
        assertEquals(0.0, account.getBalance(), 1e-9);
    }

    @Test
    void withdraw_bva_oneAboveBalance_returnsFalse() {
        assertFalse(account.withdraw(501.0));
        assertEquals(500.0, account.getBalance(), 1e-9);
    }

    // ===== Câu 3: Test tính nhất quán theo trình tự =====
    @Test
    void sequential_depositThenWithdraw_correctFinalBalance() {
        BankAccount acc = new BankAccount("ACC002", "Test User"); // balance = 0

        acc.deposit(500);                          // 0 → 500
        assertEquals(500.0, acc.getBalance(), 1e-9);

        boolean result1 = acc.withdraw(200);       // 500 → 300
        assertTrue(result1);
        assertEquals(300.0, acc.getBalance(), 1e-9);

        boolean result2 = acc.withdraw(400);       // 400 > 300 → thất bại
        assertFalse(result2);
        assertEquals(300.0, acc.getBalance(), 1e-9); // balance vẫn 300

        // Kiểm tra số dư cuối phải đúng bằng 300
        assertEquals(300.0, acc.getBalance(), 1e-9);
    }
}
