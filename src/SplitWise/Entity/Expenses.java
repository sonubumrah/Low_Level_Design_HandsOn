package SplitWise.Entity;

import SplitWise.enu.SplitStrategyType;

import java.util.List;
import java.util.UUID;

public class Expenses {
    private UUID expenseId;
    private double amount;
    private User paidBy;
    private SplitStrategyType splitStrategy;
    private List<User> involvedMembers;
    public Expenses(UUID expenseId, double amount, User paidBy, SplitStrategyType splitStrategy, List<User> involvedMembers) {
        this.expenseId = expenseId;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitStrategy = splitStrategy;
        this.involvedMembers = involvedMembers;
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
    public List<User> getInvolvedMembers() {
        return involvedMembers;
    }
    public SplitStrategyType getSplitStrategyType() {
        return splitStrategy;
    }


}
