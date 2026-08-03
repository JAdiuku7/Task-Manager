// Links one User to one Task. This is what shows up when a user
// is "assigned" a task in the app.
public class Assignment {
    private int assignmentId;
    private User user;
    private Task task;

    public Assignment(int assignmentId, User user, Task task) {
        this.assignmentId = assignmentId;
        this.user = user;
        this.task = task;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public User getUser() {
        return user;
    }

    public Task getTask() {
        return task;
    }

    @Override
    public String toString() {
        return "Assignment #" + assignmentId
                + ", User: " + user.getName()
                + ", Task: " + task.getTitle();
    }
}