package ui;

import model.Ks55324Kurs;
import model.Ks55324Polaznik;
import service.KursService;
import service.PohadjaService;
import service.PolaznikService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FrmUpisNaKurs extends JFrame {

    private final PolaznikService polaznikService = new PolaznikService();
    private final PohadjaService  pohadjaService  = new PohadjaService();
    private final KursService     kursService     = new KursService();

    private JComboBox<Ks55324Polaznik> cbPolaznik;
    private JComboBox<Ks55324Kurs> cbKurs;
    private JButton btnUpisi;
    private JButton btnCancel;

    public FrmUpisNaKurs() {
        setTitle("Upis polaznika na kurs");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 220);
        setLocationRelativeTo(null);

        // ====== SREDNJI PANEL (forma) ======
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 12, 10, 12);
        g.fill = GridBagConstraints.HORIZONTAL;

        // Polaznik
        g.gridx = 0; g.gridy = 0; g.weightx = 0;
        form.add(new JLabel("Polaznik:"), g);

        cbPolaznik = new JComboBox<>();
        cbPolaznik.setName("cbPolaznik");
        g.gridx = 1; g.weightx = 1.0;
        form.add(cbPolaznik, g);

        // Kurs
        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        form.add(new JLabel("Kurs:"), g);

        cbKurs = new JComboBox<>();
        cbKurs.setName("cbKurs");
        g.gridx = 1; g.weightx = 1.0;
        form.add(cbKurs, g);

        // ====== DONJI PANEL (dugmad) ======
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnUpisi = new JButton("Upiši");
        btnUpisi.setName("btnUpisi");
        btnUpisi.setMnemonic('U');

        btnCancel = new JButton("Odustani");
        btnCancel.setName("btnCancel");
        btnCancel.setMnemonic('O');
        btnCancel.addActionListener(e -> dispose());

        actions.add(btnCancel);
        actions.add(btnUpisi);

        // ====== RASPORED NA FREJM ======
        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        // ====== PUNJENJE PODATAKA ======
        loadPolaznici();
        loadKursevi();

        // ====== AKCIJE ======
        btnUpisi.addActionListener(e -> doUpisi());

        // Enter aktivira "Upiši"
        getRootPane().setDefaultButton(btnUpisi);

        // ESC zatvara prozor
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "close");
        getRootPane().getActionMap().put("close", new AbstractAction() {
            @Override public void actionPerformed(java.awt.event.ActionEvent e) { dispose(); }
        });
    }

    private void loadPolaznici() {
        DefaultComboBoxModel<Ks55324Polaznik> m = new DefaultComboBoxModel<>();
        List<Ks55324Polaznik> svi = polaznikService.listAll();
        for (Ks55324Polaznik p : svi) m.addElement(p);
        cbPolaznik.setModel(m);
        cbPolaznik.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel l = new JLabel(value == null ? "" : value.getPolaznikId() + " — " + value.getIme() + " " + value.getPrezime());
            if (isSelected) {
                l.setOpaque(true);
                l.setBackground(list.getSelectionBackground());
                l.setForeground(list.getSelectionForeground());
            }
            return l;
        });
    }

    private void loadKursevi() {
        DefaultComboBoxModel<Ks55324Kurs> m = new DefaultComboBoxModel<>();
        for (Ks55324Kurs k : kursService.listAll()) m.addElement(k);
        cbKurs.setModel(m);
        cbKurs.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            String txt = "";
            if (value != null) {
                String nivo = (value.getKs55324Nivo() != null && value.getKs55324Nivo().getOznaka() != null)
                        ? value.getKs55324Nivo().getOznaka() : "";
                txt = value.getKursId() + " — " + value.getNaziv() + (nivo.isEmpty() ? "" : " (" + nivo + ")");
            }
            JLabel l = new JLabel(txt);
            if (isSelected) {
                l.setOpaque(true);
                l.setBackground(list.getSelectionBackground());
                l.setForeground(list.getSelectionForeground());
            }
            return l;
        });
    }

    private void doUpisi() {
        Ks55324Polaznik p = (Ks55324Polaznik) cbPolaznik.getSelectedItem();
        Ks55324Kurs k = (Ks55324Kurs) cbKurs.getSelectedItem();
        if (p == null || k == null) {
            JOptionPane.showMessageDialog(this, "Izaberi i polaznika i kurs.", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            boolean upisano = pohadjaService.upisiPolaznikaNaKurs(p.getPolaznikId(), k.getKursId());
            if (upisano) {
                JOptionPane.showMessageDialog(this, "Polaznik je uspešno upisan na kurs.");
            } else {
                JOptionPane.showMessageDialog(this, "Ovaj polaznik je već upisan na izabrani kurs.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Greška pri upisu: " + ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
