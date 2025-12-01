import javax.swing.*;

public class LicznikView extends JFrame {

    private JTextField liczbaField = new JTextField(10);
    private JLabel wynikLabel = new JLabel("Wynik: ");
    private JButton obliczButton = new JButton("Oblicz");

    public LicznikView() {
        super("Kalkulator Kwadratu (MVC)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);

        JPanel panel = new JPanel();

        panel.add(new JLabel("Liczba:"));
        panel.add(liczbaField);
        panel.add(obliczButton);
        panel.add(wynikLabel);

        this.add(panel);
    }

    public String getLiczbaText() {
        return liczbaField.getText();
    }

    public void setWynik(int wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void addObliczListener(java.awt.event.ActionListener listener) {
        obliczButton.addActionListener(listener);
    }
}
