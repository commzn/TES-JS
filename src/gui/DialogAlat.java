package gui;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import eksepsi.DataTidakValidException;
import model.*;

public class DialogAlat extends JDialog {

    private static final long serialVersionUID = 1L;

    private final transient KontrolInventaris kontrol;
    private final JTextField isiKode = new JTextField(12);
    private final JTextField isiNama = new JTextField(24);
    private final JTextField isiTahun = new JTextField(6);
    private final JComboBox<String> pilihJenis = new JComboBox<>(
            new String[]{"Laptop", "Proyektor", "Alat Ukur", "Komponen"});
    private final JLabel labelRinci1 = new JLabel();
    private final JLabel labelRinci2 = new JLabel();
    private final JTextField isiRinci1 = new JTextField(12);
    private final JTextField isiRinci2 = new JTextField(12);
    private transient Alat hasil;

    public DialogAlat(JendelaUtama induk, KontrolInventaris kontrol) {
        super(induk, "Tambah Alat", true);   // true berarti modal
        this.kontrol = kontrol;
        susunTampilan();
        sesuaikanLabel();
        pack();
        setLocationRelativeTo(induk);
    }

    private void susunTampilan() {
        JPanel isi = new JPanel(new GridLayout(0, 2, 8, 8));
        isi.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        isi.add(new JLabel("Kode alat"));       isi.add(isiKode);
        isi.add(new JLabel("Nama alat"));       isi.add(isiNama);
        isi.add(new JLabel("Jenis"));           isi.add(pilihJenis);
        isi.add(new JLabel("Tahun perolehan")); isi.add(isiTahun);
        isi.add(labelRinci1);                   isi.add(isiRinci1);
        isi.add(labelRinci2);                   isi.add(isiRinci2);

        pilihJenis.addActionListener(e -> sesuaikanLabel());

        JButton tombolSimpan = new JButton("Simpan");
        JButton tombolBatal = new JButton("Batal");
        tombolSimpan.addActionListener(e -> prosesSimpan());
        tombolBatal.addActionListener(e -> dispose());

        JPanel bawah = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bawah.add(tombolBatal);
        bawah.add(tombolSimpan);

        setLayout(new BorderLayout());
        add(isi, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    // dua baris terakhir berubah label mengikuti jenis yang dipilih
    private void sesuaikanLabel() {
        String jenis = (String) pilihJenis.getSelectedItem();
        switch (jenis) {
            case "Laptop" -> {
                labelRinci1.setText("RAM (GB)");
                labelRinci2.setText("Charger lengkap (ya/tidak)");
            }
            case "Proyektor" -> {
                labelRinci1.setText("Lumen");
                labelRinci2.setText("Jam pakai lampu");
            }
            case "Alat Ukur" -> {
                labelRinci1.setText("Satuan");
                labelRinci2.setText("Kalibrasi terakhir (tttt-bb-hh)");
            }
            default -> {
                labelRinci1.setText("Jumlah stok");
                labelRinci2.setText("Jumlah minimum");
            }
        }
        isiRinci1.setText("");
        isiRinci2.setText("");
    }

    private void prosesSimpan() {
        try {
            Alat calon = bentukAlat();
            kontrol.periksa(calon);
            hasil = calon;
            dispose();
        } catch (DataTidakValidException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Masukan tidak valid", JOptionPane.WARNING_MESSAGE);
        }
    }

    // membentuk objek dari isian; kesalahan isian dilaporkan dengan kalimat yang jelas
    private Alat bentukAlat() throws DataTidakValidException {
        String kode = isiKode.getText().trim();
        String nama = isiNama.getText().trim();
        int tahun = angka(isiTahun, "Tahun", "2024");
        String jenis = (String) pilihJenis.getSelectedItem();
        return switch (jenis) {
            case "Laptop" -> new Laptop(kode, nama, tahun,
                    angka(isiRinci1, "RAM", "8"), yaTidak(isiRinci2, "Charger lengkap"),
                    "-", "-");
            case "Proyektor" -> new Proyektor(kode, nama, tahun,
                    angka(isiRinci1, "Lumen", "3300"), angka(isiRinci2, "Jam pakai lampu", "1200"),
                    "-", "-");
            case "Alat Ukur" -> new AlatUkur(kode, nama, tahun,
                    teks(isiRinci1, "Satuan"), tanggal(isiRinci2, "Kalibrasi terakhir"));
            default -> new Komponen(kode, nama, tahun,
                    angka(isiRinci1, "Jumlah stok", "10"), angka(isiRinci2, "Jumlah minimum", "5"));
        };
    }

    private int angka(JTextField isian, String kolom, String contoh) throws DataTidakValidException {
        try {
            int nilai = Integer.parseInt(isian.getText().trim());
            if (nilai < 0) {
                throw new DataTidakValidException(kolom, kolom + " tidak boleh negatif.");
            }
            return nilai;
        } catch (NumberFormatException e) {
            throw new DataTidakValidException(kolom,
                    kolom + " harus berupa angka, contoh " + contoh + ".");
        }
    }

    private boolean yaTidak(JTextField isian, String kolom) throws DataTidakValidException {
        String nilai = isian.getText().trim().toLowerCase();
        if (nilai.equals("ya")) { return true; }
        if (nilai.equals("tidak")) { return false; }
        throw new DataTidakValidException(kolom, kolom + " harus diisi ya atau tidak.");
    }

    private String teks(JTextField isian, String kolom) throws DataTidakValidException {
        String nilai = isian.getText().trim();
        if (nilai.isEmpty()) {
            throw new DataTidakValidException(kolom, kolom + " tidak boleh kosong.");
        }
        return nilai;
    }

    private LocalDate tanggal(JTextField isian, String kolom) throws DataTidakValidException {
        try {
            return LocalDate.parse(isian.getText().trim());
        } catch (DateTimeParseException e) {
            throw new DataTidakValidException(kolom,
                    kolom + " harus berformat tahun-bulan-tanggal, contoh 2026-03-10.");
        }
    }

    public Alat getHasil() { return hasil; }
}
