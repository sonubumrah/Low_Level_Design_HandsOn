package SplitWise.Entity;

import SplitWise.enu.SplitStrategyType;

import java.util.UUID;

public class Expenses {
    private UUID expenseId;
    private double amount;
    private User paidBy;
    private SplitStrategyType splitStrategy;
    public Expenses(UUID expenseId, double amount, User paidBy, SplitStrategyType splitStrategy) {
        this.expenseId = expenseId;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitStrategy = splitStrategy;
    }
    public UUID getExpenseId() {
        return expenseId;
    }
    public double getAmount() {
        return amount;
    }
    public User getPaidBy() {
        return paidBy;
    }
    public SplitStrategyType getSplitStrategyType() {
        return splitStrategy;
    }


}
