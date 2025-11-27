package WO;

import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.util.HashMap;
import java.io.File;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class WeddingOnlineGUI extends JFrame {
    private JComboBox<String> paketCombo;
    private JTextField hariField;
    private JTextArea hasilArea;
    private JButton hitungButton, resetButton;

    public WeddingOnlineGUI() {
        setTitle("Wedding Online Service");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("=== Wedding Online Service ===", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        panelInput.add(new JLabel("Pilih Paket:"));
        String[] paket = {
            "Paket Silver - Rp5.000.000/hari",
            "Paket Gold - Rp7.500.000/hari",
            "Paket Platinum - Rp10.000.000/hari",
            "Paket Diamond - Rp15.000.000/hari"
        };
        paketCombo = new JComboBox<>(paket);
        panelInput.add(paketCombo);

        panelInput.add(new JLabel("Berapa Hari Disewa:"));
        hariField = new JTextField();
        panelInput.add(hariField);

        hitungButton = new JButton("Hitung Total");
        resetButton = new JButton("Reset");

        panelInput.add(hitungButton);
        panelInput.add(resetButton);

        add(panelInput, BorderLayout.CENTER);

        hasilArea = new JTextArea();
        hasilArea.setEditable(false);
        hasilArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(hasilArea), BorderLayout.SOUTH);

        hitungButton.addActionListener(e -> hitungTotal());
        resetButton.addActionListener(e -> {
            hariField.setText("");
            hasilArea.setText("");
            paketCombo.setSelectedIndex(0);
        });
    }

    private void hitungTotal() {
        try {
            int hari = Integer.parseInt(hariField.getText());
            int harga = 0;
            String namaPaket = "";

            switch (paketCombo.getSelectedIndex()) {
                case 0 -> { namaPaket = "Paket Silver"; harga = 5000000; }
                case 1 -> { namaPaket = "Paket Gold"; harga = 7500000; }
                case 2 -> { namaPaket = "Paket Platinum"; harga = 10000000; }
                case 3 -> { namaPaket = "Paket Diamond"; harga = 15000000; }
            }

            int total = harga * hari;

            hasilArea.setText("""
                === Rincian Pemesanan ===
                Paket   : %s
                Durasi  : %d hari
                Total   : Rp%d
                =========================
                """.formatted(namaPaket, hari, total));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah hari yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WeddingOnlineGUI().setVisible(true);
        });
    }
}
