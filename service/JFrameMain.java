import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// Builds the window and wires each button to a method.
// It also acts as our simple in-memory "database" -- three ArrayLists that
// hold every User, Task, and Assignment created while the app is running.
public class JFrameMain extends JFrame {

    private JLabel statusLabel;

    // "Databases" (in memory -- everything disappears when the app closes)
    private List<User> users = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();

    public JFrameMain() {
        super("Task Management System");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BACKGROUND);
        root.setBorder(new EmptyBorder(24, 28, 20, 28));

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildSectionRow(), BorderLayout.CENTER);
        root.add(buildStatusFooter(), BorderLayout.SOUTH);

        this.setContentPane(root);
        this.setSize(800, 430);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Move window to bottom right of the screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = screenSize.width - this.getWidth() - 50;
        int y = screenSize.height - this.getHeight() - 50;
        this.setLocation(x, y);

        refreshStatus();
        this.setVisible(true);
    }

    // ---------- LAYOUT ----------

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(Theme.BACKGROUND);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JLabel title = new JLabel("Task Management System");
        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.TEXT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Create users, hand out tasks, and track who owns what.");
        subtitle.setFont(Theme.SUBTITLE_FONT);
        subtitle.setForeground(Theme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        return header;
    }

    private JPanel buildSectionRow() {
        JPanel row = new JPanel(new GridLayout(1, 3, 18, 0));
        row.setBackground(Theme.BACKGROUND);

        row.add(buildSection("Users", Theme.ACCENT_USERS,
                new String[] { "Create User", "List Users", "Update User", "Delete User" },
                new Runnable[] { this::createUser, this::listUsers, this::updateUser, this::deleteUser }));

        row.add(buildSection("Tasks", Theme.ACCENT_TASKS,
                new String[] { "Create Task", "List Tasks", "Update Task", "Delete Task" },
                new Runnable[] { this::createTask, this::listTasks, this::updateTask, this::deleteTask }));

        row.add(buildSection("Assignments", Theme.ACCENT_ASSIGNMENTS,
                new String[] { "Create Assignment", "List Assignments", "Update Assignment", "Delete Assignment" },
                new Runnable[] { this::createAssignment, this::listAssignments, this::updateAssignment,
                        this::deleteAssignment }));

        return row;
    }

    // One "card" per entity: a colored top bar, a section title, and its
    // four action buttons stacked underneath. Same shape for all three,
    // just a different accent color and set of buttons each time.
    private JPanel buildSection(String title, Color accent, String[] labels, Runnable[] actions) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Theme.PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(3, 0, 0, 0, accent),
                new EmptyBorder(16, 16, 16, 16)));

        JLabel sectionLabel = new JLabel(title);
        sectionLabel.setFont(Theme.SECTION_FONT);
        sectionLabel.setForeground(accent);
        sectionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(sectionLabel);
        card.add(Box.createVerticalStrut(12));

        for (int i = 0; i < labels.length; i++) {
            JButton button = createStyledButton(labels[i], accent);
            Runnable action = actions[i];
            button.addActionListener(e -> {
                action.run();
                refreshStatus();
            });
            card.add(button);
            card.add(Box.createVerticalStrut(8));
        }

        return card;
    }

    // Flat, colored button with a light hover effect. Built once here and
    // reused for every button instead of repeating the same styling code
    // twelve times.
    private JButton createStyledButton(String text, Color accent) {
        JButton button = new JButton(text);
        button.setFont(Theme.BUTTON_FONT);
        button.setForeground(Theme.TEXT);
        button.setBackground(Theme.BACKGROUND);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                new EmptyBorder(8, 10, 8, 10)));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, button.getPreferredSize().height));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(accent);
                button.setForeground(Theme.BACKGROUND);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Theme.BACKGROUND);
                button.setForeground(Theme.TEXT);
            }
        });

        return button;
    }

    private JPanel buildStatusFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        footer.setBackground(Theme.BACKGROUND);
        footer.setBorder(new EmptyBorder(16, 0, 0, 0));

        statusLabel = new JLabel();
        statusLabel.setFont(Theme.STATUS_FONT);
        statusLabel.setForeground(Theme.TEXT_MUTED);

        footer.add(statusLabel);
        return footer;
    }

    // Keeps the footer's counts in sync. Called after every action so it
    // always reflects the current state of the three lists.
    private void refreshStatus() {
        statusLabel.setText("users: " + users.size() + "   tasks: " + tasks.size()
                + "   assignments: " + assignments.size());
    }

    // ---------- CREATE ----------

    public void createUser() {
        String name = JOptionPane.showInputDialog(this, "Enter user name:");
        String email = JOptionPane.showInputDialog(this, "Enter user email:");
        try {
            User user = new User(users.size() + 1, name, email);
            users.add(user);
            JOptionPane.showMessageDialog(this, "User created: " + user);
        } catch (InvalidEmailException e) {
            // setEmail() rejected the email, so we show the reason instead of crashing.
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void createTask() {
        String title = JOptionPane.showInputDialog(this, "Enter task title:");
        // New tasks always start as "Pending" -- that's one of the three
        // statuses Task.setStatus() allows, so this always succeeds.
        Task task = new Task(String.valueOf(tasks.size() + 1), title, "Pending");
        tasks.add(task);
        JOptionPane.showMessageDialog(this, "Task created: " + task);
    }

    public void createAssignment() {
        if (users.isEmpty() || tasks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Must have at least one user and one task first!");
            return;
        }
        int userId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter user ID to assign:"));
        String taskId = JOptionPane.showInputDialog(this, "Enter task ID to assign:");

        User matchedUser = findUserById(userId);
        Task matchedTask = findTaskById(taskId);

        if (matchedUser != null && matchedTask != null) {
            Assignment assignment = new Assignment(assignments.size() + 1, matchedUser, matchedTask);
            assignments.add(assignment);
            JOptionPane.showMessageDialog(this, "Assignment created.");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid user ID or task ID.");
        }
    }

    // ---------- LIST ----------

    public void listUsers() {
        StringBuilder sb = new StringBuilder();
        for (User user : users) {
            sb.append(user).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "No users found.");
    }

    public void listTasks() {
        StringBuilder sb = new StringBuilder();
        for (Task task : tasks) {
            sb.append(task).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "No tasks found.");
    }

    public void listAssignments() {
        StringBuilder sb = new StringBuilder();
        for (Assignment assignment : assignments) {
            sb.append(assignment).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "No assignments found.");
    }

    // ---------- UPDATE ----------

    public void updateUser() {
        int userId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter user ID to update:"));
        User matchedUser = findUserById(userId);

        if (matchedUser != null) {
            String newName = JOptionPane.showInputDialog(this, "Enter new name:");
            matchedUser.setName(newName);
            JOptionPane.showMessageDialog(this, "User updated: " + matchedUser);
        } else {
            JOptionPane.showMessageDialog(this, "User not found.");
        }
    }

    public void updateTask() {
        String taskId = JOptionPane.showInputDialog(this, "Enter task ID to update:");
        Task matchedTask = findTaskById(taskId);

        if (matchedTask != null) {
            String newTitle = JOptionPane.showInputDialog(this, "Enter new title:");
            matchedTask.setTitle(newTitle);
            JOptionPane.showMessageDialog(this, "Task updated: " + matchedTask);
        } else {
            JOptionPane.showMessageDialog(this, "Task not found.");
        }
    }

    public void updateAssignment() {
        JOptionPane.showMessageDialog(this, "Assignments cannot be updated directly.");
    }

    // ---------- DELETE ----------

    public void deleteUser() {
        int userId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter user ID to delete:"));

        if (userHasAssignment(userId)) {
            JOptionPane.showMessageDialog(this, "Cannot delete a user assigned to a task!");
            return;
        }

        users.removeIf(u -> u.getUserId() == userId);
        JOptionPane.showMessageDialog(this, "User deleted if existed.");
    }

    public void deleteTask() {
        String taskId = JOptionPane.showInputDialog(this, "Enter task ID to delete:");

        if (taskHasAssignment(taskId)) {
            JOptionPane.showMessageDialog(this, "Cannot delete a task assigned to a user!");
            return;
        }

        tasks.removeIf(t -> t.getTaskId().equals(taskId));
        JOptionPane.showMessageDialog(this, "Task deleted if existed.");
    }

    public void deleteAssignment() {
        int assignmentId = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter assignment ID to delete:"));
        assignments.removeIf(a -> a.getAssignmentId() == assignmentId);
        JOptionPane.showMessageDialog(this, "Assignment deleted if existed.");
    }

    // ---------- HELPERS ----------
    // Small "search the list" methods used above. Writing them once here
    // means every Create/Update/Delete method can reuse the same logic
    // instead of repeating a loop every time.

    private User findUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    private Task findTaskById(String taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                return task;
            }
        }
        return null;
    }

    private boolean userHasAssignment(int userId) {
        for (Assignment assignment : assignments) {
            if (assignment.getUser().getUserId() == userId) {
                return true;
            }
        }
        return false;
    }

    private boolean taskHasAssignment(String taskId) {
        for (Assignment assignment : assignments) {
            if (assignment.getTask().getTaskId().equals(taskId)) {
                return true;
            }
        }
        return false;
    }

    // ---------- ENTRY POINT ----------

    public static void main(String[] args) {
        // Lightly theme the built-in dialog boxes (JOptionPane) so they
        // don't clash with the dark window they pop out of.
        UIManager.put("OptionPane.background", Theme.PANEL);
        UIManager.put("Panel.background", Theme.PANEL);
        UIManager.put("OptionPane.messageForeground", Theme.TEXT);
        UIManager.put("Button.background", Theme.BACKGROUND);
        UIManager.put("Button.foreground", Theme.TEXT);

        SwingUtilities.invokeLater(JFrameMain::new);
    }
}