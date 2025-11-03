package ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private JButton btnPolaznikCRUD;
    private JButton btnUpisNaKurs;
    private JButton btnPrikazPolaznikaKursa;

    public MainWindow() {
        setTitle("Skola stranih jezika — Glavni meni");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);

        // Panel i layout
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 16, 10, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

       //Buttoni
        btnPolaznikCRUD = new JButton("Polaznik — Unos / Brisanje");
        btnPolaznikCRUD.setName("btnPolaznikCRUD");
        gbc.gridy = 0; panel.add(btnPolaznikCRUD, gbc);

        btnUpisNaKurs = new JButton("Upis polaznika na kurs");
        btnUpisNaKurs.setName("btnUpisNaKurs");
        gbc.gridy = 1; panel.add(btnUpisNaKurs, gbc);

        btnPrikazPolaznikaKursa = new JButton("Prikaz polaznika kursa");
        btnPrikazPolaznikaKursa.setName("btnPrikazPolaznikaKursa");
        gbc.gridy = 2; panel.add(btnPrikazPolaznikaKursa, gbc);

        // Placeholder akcije
        btnPolaznikCRUD.addActionListener(e ->
        SwingUtilities.invokeLater(() -> new FrmPolaznikCRUD().setVisible(true))
        );

        btnUpisNaKurs.addActionListener(e ->
        	SwingUtilities.invokeLater(() -> new FrmUpisNaKurs().setVisible(true))
        );
        
        btnPrikazPolaznikaKursa.addActionListener(e ->
        SwingUtilities.invokeLater(() -> new FrmPrikazPolaznikaKursa().setVisible(true))
        );

        setContentPane(panel);
    }

    // Privremeni ulaz u aplikaciju
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
