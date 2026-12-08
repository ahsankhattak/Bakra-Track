import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class BakraTrackApp extends JFrame {
    private static final long serialVersionUID = 1L;

    private Farmer farmer = new Farmer();
    private CardLayout cardLayout = new CardLayout();
    private JPanel contentPanel = new JPanel(cardLayout);

    private DashboardScreen dashboardScreen;
    private GoatsScreen goatsScreen;
    private SalesScreen salesScreen;

    private JButton dashBtn, goatsBtn, salesBtn;

    public static final Color SIDEBAR_BG = new Color(24, 68, 42);
    public static final Color ACTIVE_BTN = new Color(46, 139, 87);
    public static final Color PAGE_BG = new Color(244, 247, 245);

    public BakraTrackApp() {
        setTitle("BakraTrack - Goat Farm Management System");
        setSize(980, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        try {
            farmer.loadFromFile();
        } catch (Exception ex) {
        }

        setJMenuBar(createMenuBar());

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 14, 20, 14));

        JLabel logo = new JLabel("<html><b>BakraTrack</b><br><font size='3' color='#BFE3CC'>Goat Farm System</font></html>");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setBorder(BorderFactory.createEmptyBorder(0, 6, 25, 0));
        sidebar.add(logo, BorderLayout.NORTH);

        JPanel navButtons = new JPanel(new GridLayout(3, 1, 0, 10));
        navButtons.setBackground(SIDEBAR_BG);

        dashBtn = createNavButton("Dashboard");
        goatsBtn = createNavButton("Manage Goats");
        salesBtn = createNavButton("Sales & Receipts");

        dashBtn.addActionListener(e -> showScreen("DASHBOARD"));
        goatsBtn.addActionListener(e -> showScreen("GOATS"));
        salesBtn.addActionListener(e -> showScreen("SALES"));

        navButtons.add(dashBtn);
        navButtons.add(goatsBtn);
        navButtons.add(salesBtn);

        JPanel navWrapper = new JPanel(new BorderLayout());
        navWrapper.setBackground(SIDEBAR_BG);
        navWrapper.add(navButtons, BorderLayout.NORTH);
        sidebar.add(navWrapper, BorderLayout.CENTER);

        JButton saveBtn = createNavButton("Save to File");
        saveBtn.setBackground(new Color(32, 95, 58));
        saveBtn.addActionListener(e -> saveData());
        sidebar.add(saveBtn, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);

        dashboardScreen = new DashboardScreen(farmer);
        goatsScreen = new GoatsScreen(farmer);
        salesScreen = new SalesScreen(farmer);

        contentPanel.add(dashboardScreen, "DASHBOARD");
        contentPanel.add(goatsScreen, "GOATS");
        contentPanel.add(salesScreen, "SALES");
        add(contentPanel, BorderLayout.CENTER);

        showScreen("DASHBOARD");
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem saveItem = new JMenuItem("Save to File");
        JMenuItem exitItem = new JMenuItem("Exit");
        saveItem.addActionListener(e -> saveData());
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu screenMenu = new JMenu("Screens");
        JMenuItem dashItem = new JMenuItem("Dashboard");
        JMenuItem goatsItem = new JMenuItem("Manage Goats");
        JMenuItem salesItem = new JMenuItem("Sales & Receipts");
        dashItem.addActionListener(e -> showScreen("DASHBOARD"));
        goatsItem.addActionListener(e -> showScreen("GOATS"));
        salesItem.addActionListener(e -> showScreen("SALES"));
        screenMenu.add(dashItem);
        screenMenu.add(goatsItem);
        screenMenu.add(salesItem);

        menuBar.add(fileMenu);
        menuBar.add(screenMenu);
        return menuBar;
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(SIDEBAR_BG);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void showScreen(String name) {
        dashBtn.setBackground(name.equals("DASHBOARD") ? ACTIVE_BTN : SIDEBAR_BG);
        goatsBtn.setBackground(name.equals("GOATS") ? ACTIVE_BTN : SIDEBAR_BG);
        salesBtn.setBackground(name.equals("SALES") ? ACTIVE_BTN : SIDEBAR_BG);

        dashboardScreen.refresh();
        goatsScreen.refresh();
        salesScreen.refresh();

        cardLayout.show(contentPanel, name);
    }

    public void saveData() {
        try {
            farmer.saveToFile();
            JOptionPane.showMessageDialog(this, "Data saved to goats.txt and sales.txt!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File save error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BakraTrackApp().setVisible(true));
    }
}
