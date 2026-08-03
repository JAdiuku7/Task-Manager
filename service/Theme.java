import java.awt.Color;
import java.awt.Font;

// Every color and font the UI uses lives here. Changing the look of the
// whole app means editing this one file instead of hunting through
// JFrameMain for scattered new Color(...) calls.
public class Theme {
    public static final Color BACKGROUND = new Color(0x14, 0x16, 0x1A);
    public static final Color PANEL = new Color(0x1E, 0x21, 0x26);
    public static final Color BORDER = new Color(0x2E, 0x32, 0x3A);

    public static final Color TEXT = new Color(0xEC, 0xE9, 0xE2);
    public static final Color TEXT_MUTED = new Color(0x8B, 0x8F, 0x98);

    // One accent color per section, so a user learns "blue = users,
    // amber = tasks, teal = assignments" just from using the app.
    public static final Color ACCENT_USERS = new Color(0x6C, 0x8E, 0xBF);
    public static final Color ACCENT_TASKS = new Color(0xD4, 0xA2, 0x4C);
    public static final Color ACCENT_ASSIGNMENTS = new Color(0x4F, 0xA9, 0x8C);

    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);
    public static final Font SUBTITLE_FONT = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font SECTION_FONT = new Font("SansSerif", Font.BOLD, 15);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font STATUS_FONT = new Font("Monospaced", Font.PLAIN, 12);
}