package com.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service for processing bank transactions between accounts.
 */
public class TransactionService {

  private static final Logger logger = LoggerFactory.getLogger(TransactionService.class);

  /**
   * Transfers amount from source account to destination account.
   *
   * @param source source account
   * @param destination destination account
   * @param amount amount to transfer (must be > 0)
   * @return true if transfer succeeded
   */
  public boolean transfer(BankAccount source, BankAccount destination, double amount) {
    logger.info("Transfer initiated: {} -> {}, amount: {}",
        source.getAccountId(), destination.getAccountId(), amount);

    boolean withdrawn = source.withdraw(amount);
    if (\!withdrawn) {
      logger.info("Transfer failed due to insufficient funds in account {}",
          source.getAccountId());
      return false;
    }

    destination.deposit(amount);
    logger.info("Transfer completed: {} -> {}, amount: {}",
        source.getAccountId(), destination.getAccountId(), amount);
    return true;
  }
}
