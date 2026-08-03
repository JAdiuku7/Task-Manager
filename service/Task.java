// Represents one task. Implements Displayable, so it must provide
// its own displayInfo() method (see the bottom of this file).
public class Task implements Displayable {
    private String taskId;
    private String title;
    private String status; // only "Pending", "In Progress", or "Completed" are allowed

    public Task(String taskId, String title, String status) {
        this.taskId = taskId;
        this.title = title;
        setStatus(status); // goes through validation instead of setting the field directly
    }

    public String getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Business rule: only these three statuses are allowed.
    public void setStatus(String status) {
        boolean isValid = status.equals("Pending")
                || status.equals("In Progress")
                || status.equals("Completed");

        if (!isValid) {
            throw new IllegalArgumentException("Invalid task status.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task: " + title + " [" + status + "]";
    }

    // This is the method required by the Displayable interface.
    @Override
    public void displayInfo() {
        System.out.println(this.toString());
    }
}