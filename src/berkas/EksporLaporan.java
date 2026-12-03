package berkas;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import model.Alat;

public class EksporLaporan {

    public void tulisInventaris(String namaBerkas, List<Alat> daftar)
            throws IOException {
        try (PrintWriter tulis = new PrintWriter(
                new BufferedWriter(new FileWriter(namaBerkas, StandardCharsets.UTF_8)))) {
            tulis.println("LAPORAN INVENTARIS ALAT LABORATORIUM");
            tulis.println("Tanggal cetak: " + LocalDate.now());
            tulis.println();
            tulis.printf("%-10s %-26s %-14s %-14s%n",
                    "KODE", "NAMA", "JENIS", "STATUS");
            tulis.println("-".repeat(68));
            for (Alat a : daftar) {
                tulis.printf("%-10s %-26s %-14s %-14s%n",
                        a.getKodeAlat(), a.getNama(), a.jenis(),
                        a.getStatus().getLabel());
            }
            tulis.println();
            tulis.println("Jumlah alat: " + daftar.size());
        }
    }

    /*
     * CSV lebih tepat daripada serialisasi untuk keperluan ini karena berupa
     * teks biasa yang dapat dibuka di Excel atau Numbers dan dibaca program
     * apa pun. Serialisasi menghasilkan berkas biner yang hanya dapat dibaca
     * program Java dengan kelas yang sama persis, dan tidak dapat dibuka
     * pengguna di aplikasi lembar kerja.
     */
    public void tulisCSV(String namaBerkas, List<Alat> daftar) throws IOException {
        try (PrintWriter tulis = new PrintWriter(
                new BufferedWriter(new FileWriter(namaBerkas, StandardCharsets.UTF_8)))) {
            tulis.print('\uFEFF'); // penanda UTF-8 agar Excel membaca huruf dengan benar
            tulis.print("Kode,Nama,Jenis,Tahun,Status,Siap Dipinjam\r\n");
            for (Alat a : daftar) {
                tulis.print(String.join(",",
                        kolomCSV(a.getKodeAlat()),
                        kolomCSV(a.getNama()),
                        kolomCSV(a.jenis()),
                        String.valueOf(a.getTahunPerolehan()),
                        kolomCSV(a.getStatus().getLabel()),
                        a.siapDipinjam() ? "Ya" : "Tidak") + "\r\n");
            }
        }
    }

    // nilai yang mengandung koma, kutip, atau baris baru diapit tanda kutip
    private String kolomCSV(String nilai) {
        if (nilai.contains(",") || nilai.contains("\"") || nilai.contains("\n")) {
            return "\"" + nilai.replace("\"", "\"\"") + "\"";
        }
        return nilai;
    }
}
