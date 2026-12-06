package SplitWise.controller;

import SplitWise.Entity.Expenses;
import SplitWise.Entity.Groups;
import SplitWise.Entity.User;
import SplitWise.enu.SplitStrategyType;
import SplitWise.services.GroupServices;

import java.util.List;

public class GroupController {
    private GroupServices groupService;

    public GroupController(GroupServices groupService) {
        this.groupService = groupService;
    }
    public boolean createGroup(String groupName, String groupDescription, User creator, List<User> members) {
        return groupService.createGroup(groupName, groupDescription, creator, members);

    }

    public boolean addMemberToGroup(String groupName, User user) {
        return groupService.addMemberToGroup(groupName, user);
    }
    public boolean removeMemberFromGroup(String groupName, User user) {
        return groupService.removeMemberFromGroup(groupName, user);
    }
    public boolean addExpenseToGroup(Groups group, double amount, Expenses expense, List<User> involvedMembers) {
       return groupService.addExpenseToGroup(group, expense, involvedMembers);
    }
    public boolean settleExpense(String groupName, User user1, User user2, double amount) {
        // Logic to settle an expense between two users in the group
        System.out.println("Expense of amount " + amount + " settled between '" + user1.getName() + "' and '" + user2.getName() + "' in group '" + groupName + "'.");
        return true; // Return true if the expense was settled successfully
    }
}
