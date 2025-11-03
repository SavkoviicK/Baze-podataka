package ui;

import model.Ks55324Kurs;
import model.Ks55324Polaznik;
import service.KursService;
import service.PolaznikService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmPrikazPolaznikaKursa extends JFrame {

    private final KursService kursService = new KursService();
    private final PolaznikService polaznikService = new PolaznikService();

    private JComboBox<Ks55324Kurs> cbKurs;
    private JTable tbl;
    private DefaultTableModel tm;
    private JButton btnPrikazi;
    private JButton btnZatvori;

    public FrmPrikazPolaznikaKursa() {
        setTitle("Prikaz polaznika kursa");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(640, 360);
        setLocationRelativeTo(null);

        // ===== Gornji panel =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.add(new JLabel("Kurs:"));
        cbKurs = new JComboBox<>();
        cbKurs.setName("cbKurs");
        cbKurs.setPreferredSize(new Dimension(320, 26));
        top.add(cbKurs);

        btnPrikazi = new JButton("Prikaži");
        btnPrikazi.setName("btnPrikazi");
        btnPrikazi.setMnemonic('P');
        top.add(btnPrikazi);

        // ===== Tabela =====
        tm = new DefaultTableModel(new Object[]{"ID", "Ime", "Prezime", "Email"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tbl = new JTable(tm);
        tbl.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(tbl);

        // ===== Donji panel (akcije) =====
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        btnZatvori = new JButton("Zatvori");
        btnZatvori.setName("btnZatvori");
        btnZatvori.setMnemonic('Z');
        btnZatvori.addActionListener(e -> dispose());
        bottom.add(btnZatvori);

        // ===== Raspored =====
        setLayout(new BorderLayout(8, 8));
        add(top, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // ===== Podaci i akcije =====
        loadKursevi();
        btnPrikazi.addActionListener(e -> refreshTabela());

        // Enter -> "Prikaži"
        getRootPane().setDefaultButton(btnPrikazi);

        // ESC -> zatvori prozor
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "close");
        getRootPane().getActionMap().put("close", new AbstractAction() {
            @Override public void actionPerformed(java.awt.event.ActionEvent e) { dispose(); }
        });
    }

    private void loadKursevi() {
        DefaultComboBoxModel<Ks55324Kurs> m = new DefaultComboBoxModel<>();
        for (Ks55324Kurs k : kursService.findAllOrdered()) m.addElement(k);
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

    private void refreshTabela() {
        Ks55324Kurs k = (Ks55324Kurs) cbKurs.getSelectedItem();
        if (k == null) return;

        List<Ks55324Polaznik> lista = polaznikService.listByKursId(k.getKursId());
        tm.setRowCount(0);

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nema polaznika za izabrani kurs.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Ks55324Polaznik p : lista) {
            tm.addRow(new Object[]{p.getPolaznikId(), p.getIme(), p.getPrezime(), p.getEmail()});
        }
    }
}
