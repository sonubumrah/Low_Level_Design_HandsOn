package SplitWise.strategy;

import SplitWise.Entity.Expenses;
import SplitWise.Entity.Groups;
import SplitWise.Entity.User;

import java.util.List;

public interface SplitStrategy {
    void splitExpense(Groups group, Expenses expenses, List<User> involvedMembers);
}
