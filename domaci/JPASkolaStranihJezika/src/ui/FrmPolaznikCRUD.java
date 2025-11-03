package ui;

import model.Ks55324Polaznik;
import service.PolaznikService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FrmPolaznikCRUD extends JFrame {

    private final PolaznikService service = new PolaznikService();

    // Komponente
    private JTextField tfIme, tfPrezime, tfEmail, tfTelefon;
    private JButton btnUnesi, btnObrisi, btnZatvori;
    private JComboBox<Ks55324Polaznik> cbPolaznik;

    public FrmPolaznikCRUD() {
        setTitle("Polaznik — Unos / Brisanje");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 320);
        setLocationRelativeTo(null);

        // ===== Glavni panel (forma) =====
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 12, 8, 12);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        // Red 0 — Combo za izbor postojecih polaznika
        g.gridx = 0; g.gridy = 0; g.weightx = 0;
        panel.add(new JLabel("Postojeci polaznici:"), g);
        cbPolaznik = new JComboBox<>();
        cbPolaznik.setName("cbPolaznik");
        g.gridx = 1; g.weightx = 1.0; g.gridwidth = 2;
        panel.add(cbPolaznik, g);
        g.gridwidth = 1;

        // Red 1 — Ime
        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        panel.add(new JLabel("Ime:"), g);
        tfIme = new JTextField(16); tfIme.setName("tfIme");
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1.0;
        panel.add(tfIme, g); g.gridwidth = 1;

        // Red 2 — Prezime
        g.gridx = 0; g.gridy = 2; g.weightx = 0;
        panel.add(new JLabel("Prezime:"), g);
        tfPrezime = new JTextField(16); tfPrezime.setName("tfPrezime");
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1.0;
        panel.add(tfPrezime, g); g.gridwidth = 1;

        // Red 3 — Email
        g.gridx = 0; g.gridy = 3; g.weightx = 0;
        panel.add(new JLabel("Email:"), g);
        tfEmail = new JTextField(20); tfEmail.setName("tfEmail");
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1.0;
        panel.add(tfEmail, g); g.gridwidth = 1;

        // Red 4 — Telefon
        g.gridx = 0; g.gridy = 4; g.weightx = 0;
        panel.add(new JLabel("Telefon:"), g);
        tfTelefon = new JTextField(20); tfTelefon.setName("tfTelefon");
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1.0;
        panel.add(tfTelefon, g); g.gridwidth = 1;

        // ===== Donji panel (akcije) =====
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        btnUnesi = new JButton("Unesi novog polaznika");
        btnUnesi.setName("btnUnesi");
        btnUnesi.setMnemonic('U');

        btnObrisi = new JButton("Obrisi izabrano");
        btnObrisi.setName("btnObrisi");
        btnObrisi.setMnemonic('B');

        btnZatvori = new JButton("Zatvori");
        btnZatvori.setName("btnZatvori");
        btnZatvori.setMnemonic('Z');
        btnZatvori.addActionListener(e -> dispose());

        actions.add(btnZatvori);
        actions.add(btnObrisi);
        actions.add(btnUnesi);

        // ===== Raspored na frejm =====
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        // ===== Ucitavanje podataka u combo =====
        refreshCombo();

        // ===== Akcije =====
        btnUnesi.addActionListener(e -> doUnos());
        btnObrisi.addActionListener(e -> doBrisanje());

        // Enter aktivira "Unesi"
        getRootPane().setDefaultButton(btnUnesi);

        // ESC zatvara prozor
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "close");
        getRootPane().getActionMap().put("close", new AbstractAction() {
            @Override public void actionPerformed(java.awt.event.ActionEvent e) { dispose(); }
        });
    }

    private void refreshCombo() {
        DefaultComboBoxModel<Ks55324Polaznik> model = new DefaultComboBoxModel<>();
        List<Ks55324Polaznik> svi = service.listAll();
        for (Ks55324Polaznik p : svi) model.addElement(p);
        cbPolaznik.setModel(model);

        // Omoguci/Onemoguci dugme Obrisi u zavisnosti od sadrzaja
        btnObrisi.setEnabled(model.getSize() > 0);

        cbPolaznik.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel l = new JLabel();
            if (value != null) l.setText(value.getPolaznikId() + " — " + value.getIme() + " " + value.getPrezime());
            if (isSelected) {
                l.setOpaque(true);
                l.setBackground(list.getSelectionBackground());
                l.setForeground(list.getSelectionForeground());
            }
            return l;
        });

        if (model.getSize() > 0 && cbPolaznik.getSelectedIndex() < 0) {
            cbPolaznik.setSelectedIndex(0);
        }
    }

    private void doUnos() {
        String ime = tfIme.getText().trim();
        String prezime = tfPrezime.getText().trim();
        String email = tfEmail.getText().trim();
        String telefon = tfTelefon.getText().trim();

        if (ime.isEmpty() || prezime.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ime i prezime su obavezni.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Jednostavna validacija email-a
        if (!email.isEmpty() && !email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Email mora da sadrzi @.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Ks55324Polaznik p = new Ks55324Polaznik();
        p.setIme(ime);
        p.setPrezime(prezime);
        if (!email.isEmpty()) p.setEmail(email);
        if (!telefon.isEmpty()) p.setTelefon(telefon);

        try {
            service.save(p);
            JOptionPane.showMessageDialog(this, "Polaznik uspesno unet.");
            tfIme.setText(""); tfPrezime.setText(""); tfEmail.setText(""); tfTelefon.setText("");
            tfIme.requestFocusInWindow();
            refreshCombo();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Greska pri unosu: " + ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doBrisanje() {
        Ks55324Polaznik sel = (Ks55324Polaznik) cbPolaznik.getSelectedItem();
        if (sel == null) {
            JOptionPane.showMessageDialog(this, "Nema izabranog polaznika.");
            return;
        }
        int opt = JOptionPane.showConfirmDialog(
                this,
                "Obrisati polaznika: " + sel.getIme() + " " + sel.getPrezime() + "?",
                "Potvrda",
                JOptionPane.YES_NO_OPTION
        );
        if (opt != JOptionPane.YES_OPTION) return;

        try {
            service.deleteById(sel.getPolaznikId());
            JOptionPane.showMessageDialog(this, "Polaznik obrisan.");
            refreshCombo();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Greska pri brisanju: " + ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }
}
