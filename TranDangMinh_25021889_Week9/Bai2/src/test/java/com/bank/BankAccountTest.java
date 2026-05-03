package com.bank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void testDeposit() {
        BankAccount account = new BankAccount("ACC001", 1000.0);
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawSuccess() {
        BankAccount account = new BankAccount("ACC002", 1000.0);
        assertTrue(account.withdraw(300.0));
        assertEquals(700.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawInsufficientFunds() {
        BankAccount account = new BankAccount("ACC003", 100.0);
        assertFalse(account.withdraw(500.0));
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void testNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class,
            () -> new BankAccount("ACC004", -100.0));
    }

    @Test
    void testTransfer() {
        BankAccount src = new BankAccount("SRC", 1000.0);
        BankAccount dst = new BankAccount("DST", 0.0);
        TransactionService service = new TransactionService();
        assertTrue(service.transfer(src, dst, 400.0));
        assertEquals(600.0, src.getBalance(), 0.001);
        assertEquals(400.0, dst.getBalance(), 0.001);
    }
}
