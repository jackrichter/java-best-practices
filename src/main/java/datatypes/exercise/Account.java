package datatypes.exercise;

import java.math.BigDecimal;

/// # ***Float precision exercise using BigDecimals***
public class Account {

    private BigDecimal balance;

    public Account() {
        this.balance = BigDecimal.ZERO;
    }

    public void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }

    public String getBalanceString() {
        return this.balance.toString();
    }
}
