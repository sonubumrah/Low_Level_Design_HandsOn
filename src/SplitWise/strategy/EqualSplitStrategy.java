package SplitWise.strategy;

import SplitWise.Entity.Expenses;
import SplitWise.Entity.Groups;
import SplitWise.Entity.User;

import java.util.List;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public void splitExpense(Groups group, Expenses expenses, List<User> involvedMembers) {
        double splitAmount = expenses.getAmount() / involvedMembers.size();
        User paidBy = expenses.getPaidBy();
        group.getExpenses().add(expenses);
        for(User user : involvedMembers) {
            // Logic to update each user's balance with the split amount
            System.out.println("User: " + user.getName() + " owes: " + splitAmount);
            if(!user.equals(paidBy)) {
                // Update the balance for the user who owes money
                System.out.println("Updating balance for " + user.getName() + ": owes " + splitAmount + " to " + paidBy.getName());
                user.getBalanceSheet().getExpenses().put(paidBy, user.getBalanceSheet().getExpenses().getOrDefault(paidBy, 0.0) + splitAmount);
            }
            else {
                // Update the balance for the user who paid
                System.out.println("Updating balance for " + paidBy.getName() + ": paid " + splitAmount * (involvedMembers.size() - 1));
                paidBy.getBalanceSheet().getExpenses().put(paidBy, paidBy.getBalanceSheet().getExpenses().getOrDefault(paidBy, 0.0) - splitAmount * (involvedMembers.size() - 1));
            }

        }
    }


}
