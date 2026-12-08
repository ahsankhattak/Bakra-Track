import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SalesScreen extends JPanel {
    private static final long serialVersionUID = 1L;

    private Farmer farmer;
    private DefaultTableModel saleModel;
    private JTable saleTable;
    private JTextArea receiptArea = new JTextArea(12, 32);

    public SalesScreen(Farmer farmer) {
        this.farmer = farmer;

        setLayout(new BorderLayout(12, 12));
        setBackground(BakraTrackApp.PAGE_BG);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Sales & Receipts (Screen 3)");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(BakraTrackApp.SIDEBAR_BG);
        add(title, BorderLayout.NORTH);

        String[] cols = {"Receipt No", "Goat Tag", "Breed", "Buyer Name", "Price (Rs)"};
        saleModel = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int r, int c) { return false; }
        };
        saleTable = new JTable(saleModel);
        saleTable.setRowHeight(26);
        saleTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        saleTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        saleTable.getTableHeader().setBackground(BakraTrackApp.SIDEBAR_BG);
        saleTable.getTableHeader().setForeground(Color.WHITE);
        saleTable.getSelectionModel().addListSelectionListener(e -> showReceipt());

        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        receiptArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        receiptArea.setText("Click any sale in the table to view its receipt.");

        JScrollPane receiptScroll = new JScrollPane(receiptArea);
        receiptScroll.setBorder(BorderFactory.createTitledBorder("Receipt Preview"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(saleTable), receiptScroll);
        split.setDividerLocation(420);
        split.setResizeWeight(0.6);
        add(split, BorderLayout.CENTER);
    }

    public void refresh() {
        saleModel.setRowCount(0);
        for (Sale s : farmer.getSales()) {
            saleModel.addRow(new Object[]{
                s.getReceiptNo(), s.getGoatTag(), s.getBreed(),
                s.getBuyerName(), String.format("%.0f", s.getTotalPrice())
            });
        }
    }

    private void showReceipt() {
        int row = saleTable.getSelectedRow();
        if (row >= 0 && row < farmer.getSales().size()) {
            receiptArea.setText(farmer.getSales().get(row).getReceiptText());
        }
    }
}
