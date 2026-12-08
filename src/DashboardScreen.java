import javax.swing.*;
import java.awt.*;

public class DashboardScreen extends JPanel {
    private static final long serialVersionUID = 1L;

    private Farmer farmer;

    private JLabel totalVal = new JLabel("0");
    private JLabel availVal = new JLabel("0");
    private JLabel soldVal = new JLabel("0");
    private JLabel revVal = new JLabel("Rs. 0");

    public DashboardScreen(Farmer farmer) {
        this.farmer = farmer;

        setLayout(new BorderLayout(16, 16));
        setBackground(BakraTrackApp.PAGE_BG);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel title = new JLabel("Farm Dashboard (Screen 1)");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(BakraTrackApp.SIDEBAR_BG);
        add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 16, 16));
        cards.setBackground(BakraTrackApp.PAGE_BG);
        cards.add(createCard("Total Goats", totalVal, new Color(46, 139, 87)));
        cards.add(createCard("Available for Sale", availVal, new Color(41, 128, 185)));
        cards.add(createCard("Goats Sold", soldVal, new Color(142, 68, 173)));
        cards.add(createCard("Total Revenue", revVal, new Color(211, 84, 0)));
        add(cards, BorderLayout.CENTER);
    }

    private JPanel createCard(String label, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, accent),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel title = new JLabel(label);
        title.setFont(new Font("SansSerif", Font.PLAIN, 14));
        title.setForeground(Color.GRAY);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valueLabel.setForeground(new Color(33, 37, 41));

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    public void refresh() {
        int total = farmer.getGoats().size();
        int sold = farmer.getSoldCount();
        totalVal.setText(String.valueOf(total));
        availVal.setText(String.valueOf(total - sold));
        soldVal.setText(String.valueOf(sold));
        revVal.setText("Rs. " + String.format("%.0f", farmer.getTotalRevenue()));
    }
}
