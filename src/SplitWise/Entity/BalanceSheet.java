package SplitWise.Entity;

import java.util.List;
import java.util.Map;

public class BalanceSheet {
    private User user;
    private Map<User, Double> expenses; // Map of other users and the amount they owe to this user

    public BalanceSheet(User user, Map<User, Double> expenses) {
        this.user = user;
        this.expenses = expenses;
    }

    // Getters and setters
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Map<User, Double> getExpenses() {
        return expenses;
    }

    public void setExpenses(Map<User, Double> expenses) {
        this.expenses = expenses;
    }
}
