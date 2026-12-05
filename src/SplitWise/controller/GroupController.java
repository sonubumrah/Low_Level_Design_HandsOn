package SplitWise.controller;

import SplitWise.Entity.User;
import SplitWise.enu.SplitStrategy;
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
    public boolean addExpenseToGroup(String groupName, double amount, User paidBy, List<User> involvedMembers, SplitStrategy splitStrategy) {
       return groupService.addExpenseToGroup(groupName, amount, paidBy, involvedMembers, splitStrategy);
    }
    public boolean settleExpense(String groupName, User user1, User user2, double amount) {
        // Logic to settle an expense between two users in the group
        System.out.println("Expense of amount " + amount + " settled between '" + user1.getName() + "' and '" + user2.getName() + "' in group '" + groupName + "'.");
        return true; // Return true if the expense was settled successfully
    }
}
