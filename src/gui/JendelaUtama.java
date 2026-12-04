package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import eksepsi.SipalabException;
import model.Alat;

public class JendelaUtama extends JFrame {

    private static final long serialVersionUID = 1L;

    private final transient KontrolInventaris kontrol;
    private final ModelTabelAlat modelTabel = new ModelTabelAlat();
    private final JTable tabel = new JTable(modelTabel);
    private final JTextField isiCari = new JTextField(18);
    private final JLabel labelStatus = new JLabel(" ");

    public JendelaUtama(KontrolInventaris kontrol) {
        super("SIPALAB, Sistem Peminjaman Alat Laboratorium");
        this.kontrol = kontrol;
        susunTampilan();
        muatData();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JButton tombolCari = new JButton("Cari");
        JButton tombolTambah = new JButton("Tambah");
        JButton tombolHapus = new JButton("Hapus");
        JButton tombolMuat = new JButton("Muat Ulang");

        // setiap handler hanya berisi SATU baris pemanggilan
        tombolCari.addActionListener(e -> aksiCari());
        tombolTambah.addActionListener(e -> aksiTambah());
        tombolHapus.addActionListener(e -> aksiHapus());
        tombolMuat.addActionListener(e -> muatData());
        isiCari.addActionListener(e -> aksiCari());

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        atas.add(new JLabel("Cari"));
        atas.add(isiCari);
        atas.add(tombolCari);
        atas.add(tombolTambah);
        atas.add(tombolHapus);
        atas.add(tombolMuat);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);

        setLayout(new BorderLayout());
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(labelStatus, BorderLayout.SOUTH);
    }

    private void muatData() {
        try {
            kontrol.muatDariSumber();
            modelTabel.muat(kontrol.daftarTampil());
            perbaruiStatus();
        } catch (SipalabException e) {
            tampilkanGalat(e);
        }
    }

    private void aksiCari() {
        modelTabel.muat(kontrol.cari(isiCari.getText()));
    }

    private void aksiTambah() {
        DialogAlat dialog = new DialogAlat(this, kontrol);
        dialog.setVisible(true);
        // baris berikut baru dijalankan setelah dialog ditutup
        Alat baru = dialog.getHasil();
        if (baru == null) { return; }
        try {
            kontrol.tambah(baru);
            modelTabel.muat(kontrol.daftarTampil());
            perbaruiStatus();
        } catch (SipalabException e) {
            tampilkanGalat(e);
        }
    }

    private void aksiHapus() {
        Alat dipilih = modelTabel.barisKe(tabel.getSelectedRow());
        if (dipilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih dulu alat yang akan dihapus pada tabel.",
                    "Belum ada yang dipilih", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int jawaban = JOptionPane.showConfirmDialog(this,
                "Hapus alat " + dipilih.getNama() + " (" + dipilih.getKodeAlat() + ")?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (jawaban != JOptionPane.YES_OPTION) { return; }
        try {
            kontrol.hapus(dipilih.getKodeAlat());
            modelTabel.muat(kontrol.daftarTampil());
            perbaruiStatus();
        } catch (SipalabException e) {
            tampilkanGalat(e);
        }
    }

    private void perbaruiStatus() {
        labelStatus.setText("Total alat: " + kontrol.jumlahTotal()
                + " | Siap dipinjam: " + kontrol.jumlahSiap()
                + " | Sumber: " + kontrol.namaSumber());
    }

    private void tampilkanGalat(SipalabException e) {
        JOptionPane.showMessageDialog(this, e.getMessage(),
                "Terjadi kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
