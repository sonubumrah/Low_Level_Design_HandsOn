package SplitWise.strategy;

import SplitWise.Entity.Expenses;
import SplitWise.Entity.Groups;
import SplitWise.Entity.User;

import java.util.List;

public class ExactSplitStrategy implements SplitStrategy {
    @Override
    public void splitExpense(Groups group, Expenses expenses, List<User> involvedMembers) {
        // Logic for exact split
        double individualShare = expenses.getAmount() / involvedMembers.size();
        for (User user : involvedMembers) {
            System.out.println("User '" + user.getName() + "' owes: " + individualShare);
        }
    }
}
