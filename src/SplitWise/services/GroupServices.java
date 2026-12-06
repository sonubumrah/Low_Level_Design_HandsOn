package SplitWise.services;

import SplitWise.Entity.Expenses;
import SplitWise.Entity.Groups;
import SplitWise.Entity.User;
import SplitWise.enu.SplitStrategyType;
import SplitWise.strategy.SplitStrategy;
import SplitWise.strategy.SplitStrategyFactory;

import java.util.List;
import java.util.UUID;

public class GroupServices {
    private List<Groups> groups;
    private SplitStrategy splitStrategy;
    private SplitStrategyFactory splitStrategyFactory;

    public GroupServices(List<Groups> groups) {
        this.groups = groups;
    }

    public boolean createGroup(String groupName, String groupDescription, User creator, List<User> members) {
        Groups newGroup = new Groups(UUID.randomUUID(), groupName, groupDescription, creator.getUserId(), members, creator);
        groups.add(newGroup);
        return true;
    }
    public boolean addMemberToGroup(String groupName, User user) {
        // Logic to add a member to a group
        if (groups != null) {
            for (Groups group : groups) {
                if (group.getGroupName().equals(groupName)) {
                    List<User> members = group.getGroupMembers();
                    if (!members.contains(user)) {
                        members.add(user);
                        System.out.println("Member '" + user.getName() + "' added to group '" + groupName + "'.");
                    } else {
                        System.out.println("Member '" + user.getName() + "' is already in group '" + groupName + "'.");
                    }
                    return true;
                }
            }
            System.out.println("Group '" + groupName + "' not found.");
        } else {
            System.out.println("No groups available.");
        }
        return false;
    }
    public boolean removeMemberFromGroup(String groupName, User user) {
        // Logic to remove a member from a group
        if (groups != null) {
            for (Groups group : groups) {
                if (group.getGroupName().equals(groupName)) {
                    List<User> members = group.getGroupMembers();
                    if (members.contains(user)) {
                        members.remove(user);
                        System.out.println("Member '" + user.getName() + "' removed from group '" + groupName + "'.");
                        return true;
                    } else {
                        System.out.println("Member '" + user.getName() + "' is not in group '" + groupName + "'.");
                    }
                    return false;
                }
            }
            System.out.println("Group '" + groupName + "' not found.");
        } else {
            System.out.println("No groups available.");
        }
        return false;
    }
    public boolean addExpenseToGroup(Groups group, Expenses expense, List<User> involvedMembers) {
        if(group == null || expense == null || involvedMembers == null || involvedMembers.isEmpty()) {
            System.out.println("Invalid input parameters for adding expense.");
            return false;
        }
        splitStrategy=SplitStrategyFactory.getSplitStrategy(expense.getSplitStrategyType());
        if(splitStrategy==null) {
            System.out.println("Invalid split strategy type.");
            return false;
        }
        splitStrategy.splitExpense(group, expense, involvedMembers);
        return true;
    }
    public boolean settleExpense(Groups group, User user1, User user2) {
       if(group == null || user1 == null || user2 == null) {
            System.out.println("Invalid input parameters for settling expense.");
            return false;
        }
       boolean user1InGroup = false;
       boolean user2InGroup = false;
        for(User user: group.getGroupMembers()) {
            if(user.getUserId().equals(user1.getUserId())) {
                user1InGroup = true;
            }
            if(user.getUserId().equals(user2.getUserId())) {
                user2InGroup = true;
            }
        }
        if(!user1InGroup || !user2InGroup) {
            System.out.println("One or both users are not in the group.");
            return false;
        }
        user1.getBalanceSheet().getExpenses().put(user2, 0.0);
        user2.getBalanceSheet().getExpenses().put(user1, 0.0);
        // Logic to settle the expense between user1 and user2
        System.out.println("Expense settled between '" + user1.getName() + "' and '" + user2.getName() + "' in group '" + group.getGroupName() + "'.");

        return true;
        }

    }

