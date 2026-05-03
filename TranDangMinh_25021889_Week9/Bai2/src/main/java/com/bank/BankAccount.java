package com.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Represents a bank account with deposit and withdrawal operations.
 */
public class BankAccount {

  private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);

  private final String accountId;
  private double balance;

  /**
   * Creates a new BankAccount.
   *
   * @param accountId unique account identifier
   * @param initialBalance starting balance (must be >= 0)
   */
  public BankAccount(String accountId, double initialBalance) {
    if (initialBalance < 0) {
      logger.error("Attempt to create account {} with negative balance: {}",
          accountId, initialBalance);
      throw new IllegalArgumentException("Initial balance cannot be negative");
    }
    this.accountId = accountId;
    this.balance = initialBalance;
    // INFO: quan trọng - tài khoản được tạo thành công
    logger.info("Account {} created with initial balance: {}", accountId, initialBalance);
  }

  /**
   * Deposits an amount into the account.
   *
   * @param amount amount to deposit (must be > 0)
   */
  public void deposit(double amount) {
    if (amount <= 0) {
      // ERROR: hành động không hợp lệ cần ghi lại để audit
      logger.error("Invalid deposit amount {} for account {}", amount, accountId);
      throw new IllegalArgumentException("Deposit amount must be positive");
    }
    balance += amount;
    // INFO: mốc nghiệp vụ quan trọng - tiền đã vào tài khoản
    logger.info("Deposited {} to account {}. New balance: {}", amount, accountId, balance);
  }

  /**
   * Withdraws an amount from the account.
   *
   * @param amount amount to withdraw (must be > 0 and <= balance)
   * @return true if withdrawal succeeded
   */
  public boolean withdraw(double amount) {
    if (amount <= 0) {
      logger.error("Invalid withdrawal amount {} for account {}", amount, accountId);
      throw new IllegalArgumentException("Withdrawal amount must be positive");
    }
    if (amount > balance) {
      // INFO: không phải lỗi hệ thống, chỉ là nghiệp vụ không thỏa mãn
      logger.info("Insufficient funds for account {}. Requested: {}, Available: {}",
          accountId, amount, balance);
      return false;
    }
    balance -= amount;
    logger.info("Withdrew {} from account {}. New balance: {}", amount, accountId, balance);
    return true;
  }

  /**
   * Returns current balance.
   *
   * @return current balance
   */
  public double getBalance() {
    return balance;
  }

  /**
   * Returns account ID.
   *
   * @return account identifier
   */
  public String getAccountId() {
    return accountId;
  }
}
