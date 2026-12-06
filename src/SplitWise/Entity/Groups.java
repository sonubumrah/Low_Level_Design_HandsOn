package SplitWise.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Groups {
    private UUID groupId;
    private String groupName;
    private String groupDescription;
    private String groupOwnerId;
    private List<User> groupMembers;
    private User creator;
    private List<Expenses> expenses= new ArrayList<>();
    public Groups(UUID groupId, String groupName, String groupDescription, String groupOwnerId, List<User> groupMembers, User creator) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.groupDescription = groupDescription;
        this.groupOwnerId = groupOwnerId;
        this.groupMembers = groupMembers;
        this.creator = creator;
    }

    // Getters and setters
    public UUID getGroupId() {
        return groupId;
    }

    public void setGroupId(UUID groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupDescription() {
        return groupDescription;
    }

    public void setGroupDescription(String groupDescription) {
        this.groupDescription = groupDescription;
    }

    public String getGroupOwnerId() {
        return groupOwnerId;
    }

    public void setGroupOwnerId(String groupOwnerId) {
        this.groupOwnerId = groupOwnerId;
    }

    public List<User> getGroupMembers() {
        return groupMembers;
    }

    public void setGroupMembers(List<User> groupMembers) {
        this.groupMembers = groupMembers;
    }

    public User getCreator() {
        return creator;
    }

    public void setCreator(User creator) {
        this.creator = creator;
    }
    public List<Expenses> getExpenses() {
        return expenses;
    }
}
