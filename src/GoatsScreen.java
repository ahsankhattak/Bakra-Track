import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GoatsScreen extends JPanel {
    private static final long serialVersionUID = 1L;

    private Farmer farmer;
    private JTextField tagField = new JTextField(6);
    private JTextField breedField = new JTextField(8);
    private JTextField ageField = new JTextField(4);
    private JTextField weightField = new JTextField(4);
    private JCheckBox vacCheck = new JCheckBox("Vaccinated");

    private JRadioButton allRadio = new JRadioButton("All", true);
    private JRadioButton availRadio = new JRadioButton("Available");
    private JRadioButton soldRadio = new JRadioButton("Sold");

    private DefaultTableModel tableModel;
    private JTable goatTable;

    public GoatsScreen(Farmer farmer) {
        this.farmer = farmer;

        setLayout(new BorderLayout(10, 10));
        setBackground(BakraTrackApp.PAGE_BG);
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(BakraTrackApp.PAGE_BG);

        JLabel title = new JLabel("Manage Goats (Screen 2)");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(BakraTrackApp.SIDEBAR_BG);
        top.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 8));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createLineBorder(new Color(220, 226, 222)));
        vacCheck.setBackground(Color.WHITE);
        form.add(new JLabel("Tag:")); form.add(tagField);
        form.add(new JLabel("Breed:")); form.add(breedField);
        form.add(new JLabel("Age:")); form.add(ageField);
        form.add(new JLabel("Weight:")); form.add(weightField);
        form.add(vacCheck);

        JButton addBtn = createBtn("Add Goat", BakraTrackApp.ACTIVE_BTN);
        addBtn.addActionListener(e -> addGoat());
        form.add(addBtn);
        top.add(form, BorderLayout.CENTER);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        filterPanel.setBackground(BakraTrackApp.PAGE_BG);
        ButtonGroup group = new ButtonGroup();
        group.add(allRadio);
        group.add(availRadio);
        group.add(soldRadio);
        allRadio.setBackground(BakraTrackApp.PAGE_BG);
        availRadio.setBackground(BakraTrackApp.PAGE_BG);
        soldRadio.setBackground(BakraTrackApp.PAGE_BG);
        allRadio.addActionListener(e -> refresh());
        availRadio.addActionListener(e -> refresh());
        soldRadio.addActionListener(e -> refresh());

        filterPanel.add(new JLabel("Filter:"));
        filterPanel.add(allRadio);
        filterPanel.add(availRadio);
        filterPanel.add(soldRadio);
        top.add(filterPanel, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        String[] cols = {"Tag", "Breed", "Age (mo)", "Weight (kg)", "Vaccinated", "Price (Rs)", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int r, int c) { return false; }
        };
        goatTable = new JTable(tableModel);
        goatTable.setRowHeight(26);
        goatTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        goatTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        goatTable.getTableHeader().setBackground(BakraTrackApp.SIDEBAR_BG);
        goatTable.getTableHeader().setForeground(Color.WHITE);
        add(new JScrollPane(goatTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setBackground(BakraTrackApp.PAGE_BG);

        JButton feedBtn = createBtn("Feed", new Color(41, 128, 185));
        JButton vacBtn = createBtn("Vaccinate", new Color(46, 139, 87));
        JButton sellBtn = createBtn("Sell Goat", new Color(211, 84, 0));
        JButton removeBtn = createBtn("Remove", new Color(192, 57, 43));

        feedBtn.addActionListener(e -> feedGoat());
        vacBtn.addActionListener(e -> vaccinateGoat());
        sellBtn.addActionListener(e -> sellGoat());
        removeBtn.addActionListener(e -> removeGoat());

        buttons.add(feedBtn);
        buttons.add(vacBtn);
        buttons.add(sellBtn);
        buttons.add(removeBtn);
        add(buttons, BorderLayout.SOUTH);
    }

    private JButton createBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return btn;
    }

    private void addGoat() {
        try {
            int age = Integer.parseInt(ageField.getText().trim());
            double weight = Double.parseDouble(weightField.getText().trim());
            Goat g = new Goat(tagField.getText(), breedField.getText(), age, weight);
            if (vacCheck.isSelected()) {
                g.vaccinate();
            }
            farmer.addGoat(g);
            tagField.setText(""); breedField.setText("");
            ageField.setText(""); weightField.setText("");
            vacCheck.setSelected(false);
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers for Age and Weight.");
        } catch (InvalidDataException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private String getSelectedTag() {
        int row = goatTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a goat from the table first.");
            return null;
        }
        return tableModel.getValueAt(row, 0).toString();
    }

    private void feedGoat() {
        String tag = getSelectedTag();
        if (tag == null) return;
        String input = JOptionPane.showInputDialog(this, "Enter feed in kg (1 to 10):");
        if (input == null) return;
        try {
            farmer.feedGoat(tag, Double.parseDouble(input.trim()));
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        } catch (InvalidDataException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void vaccinateGoat() {
        String tag = getSelectedTag();
        if (tag == null) return;
        try {
            farmer.vaccinateGoat(tag);
            refresh();
        } catch (InvalidDataException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void sellGoat() {
        String tag = getSelectedTag();
        if (tag == null) return;
        String buyer = JOptionPane.showInputDialog(this, "Enter Buyer Name:");
        if (buyer == null) return;
        try {
            Sale sale = farmer.sellGoat(tag, buyer);
            refresh();
            JOptionPane.showMessageDialog(this, sale.getReceiptText(), "Sale Complete", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidDataException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void removeGoat() {
        String tag = getSelectedTag();
        if (tag == null) return;
        try {
            farmer.removeGoat(tag);
            refresh();
        } catch (InvalidDataException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public void refresh() {
        tableModel.setRowCount(0);
        for (Goat g : farmer.getGoats()) {
            if (availRadio.isSelected() && g.getStatus() != GoatStatus.AVAILABLE) continue;
            if (soldRadio.isSelected() && g.getStatus() != GoatStatus.SOLD) continue;

            tableModel.addRow(new Object[]{
                g.getTag(), g.getBreed(), g.getAge(), g.getWeight(),
                g.isVaccinated() ? "Yes" : "No",
                String.format("%.0f", g.calculatePrice()),
                g.getStatus().name()
            });
        }
    }
}
