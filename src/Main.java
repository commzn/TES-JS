import java.io.FileWriter;
import java.io.IOException;
import java.io.InvalidClassException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import basisdata.AlatDAO;
import basisdata.AlatDAOMemori;
import basisdata.AlatDAOMySQL;
import basisdata.KoneksiDB;
import berkas.EksporLaporan;
import berkas.PenyimpanBerkas;
import eksepsi.*;
import koleksi.Keranjang;
import layanan.*;
import model.*;
import pembanding.UrutNama;
import pembanding.UrutStatusLaluNama;
import pembanding.UrutTahun;
import transaksi.DetailPeminjaman;
import transaksi.Peminjaman;

public class Main {
    public static void main(String[] args) {
        InventarisLab inventaris = new InventarisLab();

        Laptop lap = new Laptop("LP-001", "Lenovo ThinkPad T14", 2023, 16, true,
                "SN-LP001-1102", "Lab Pemrograman 1");
        Laptop lap2 = new Laptop("LP-002", "Asus VivoBook 14", 2024, 8, false,
                "SN-LP002-8841", "Lab Pemrograman 2");
        Proyektor pro = new Proyektor("PJ-001", "Epson EB-X51", 2022, 3300, 1200,
                "SN-PJ001-5520", "Ruang Kelas B3");
        Komponen km2 = new Komponen("KM-002", "Adaptor USB-C ke HDMI", 2022, 3, 5);

        inventaris.tambah(lap);
        inventaris.tambah(lap2);
        inventaris.tambah(pro);
        inventaris.tambah(new Proyektor("PJ-002", "BenQ MS550", 2023, 3600, 2450,
                "SN-PJ002-7733", "Ruang Kelas B1"));
        inventaris.tambah(new AlatUkur("AU-001", "Multimeter Fluke 117", 2020,
                "volt", LocalDate.of(2024, 3, 10)));
        inventaris.tambah(new AlatUkur("AU-002", "Osiloskop Rigol", 2021,
                "hertz", LocalDate.now().minusMonths(4)));
        inventaris.tambah(new Komponen("KM-001", "Kabel HDMI 2 meter", 2021, 12, 5));
        inventaris.tambah(km2);

        System.out.println("=== Status seluruh alat ===");
        inventaris.cetakStatus();

        System.out.println();
        System.out.println("=== Jadwal kalibrasi ===");
        inventaris.cetakJadwalKalibrasi();

        System.out.println();
        System.out.println("=== Job Sheet 3, tugas mandiri ===");
        System.out.println("Jumlah alat siap dipinjam: " + inventaris.hitungSiapDipinjam());
        System.out.println("Alat yang belum siap:");
        for (Alat a : inventaris.daftarTidakSiap()) {
            System.out.println("- " + a.getNama());
        }

        System.out.println();
        System.out.println("=== Job Sheet 4: pengujian relasi ===");
        Mahasiswa mhs = new Mahasiswa("2205062001", "Rani Simatupang", "TRPL");
        Petugas ptg = new Petugas("198701012015041002", "Bapak Sutrisno");

        Laboratorium lab = new Laboratorium("LAB-RPL", "Laboratorium Rekayasa PL");
        lab.tambahAlat(lap);
        lab.tambahAlat(pro);
        System.out.println("Jumlah alat di lab: " + lab.jumlahAlat());

        Peminjaman pinjam = new Peminjaman("PJM-0001", mhs, ptg);
        pinjam.tambahDetail(lap, 1);
        pinjam.tambahDetail(pro, 2);
        System.out.println("Peminjam: " + pinjam.getPeminjam().getNama()
                + ", disetujui oleh " + pinjam.getPenyetuju().getNama());
        System.out.println("Total item dipinjam: " + pinjam.totalItem());
        for (DetailPeminjaman d : pinjam.getDetail()) {
            System.out.println("  " + d.baris());
        }

        System.out.println();
        System.out.println("=== Job Sheet 4, tugas mandiri: keterlambatan ===");
        cobaKembalikan(pinjam);
        System.out.println(pinjam.getNomorPeminjaman() + " terlambat "
                + pinjam.hitungHariTerlambat() + " hari");

        Peminjaman lama = new Peminjaman("PJM-0002", mhs, ptg, LocalDate.now().minusDays(10));
        lama.tambahDetail(lap, 1);
        System.out.println(lama.getNomorPeminjaman() + " dipinjam 10 hari lalu, belum kembali, terlambat "
                + lama.hitungHariTerlambat() + " hari");
        cobaKembalikan(lama);
        System.out.println(lama.getNomorPeminjaman() + " setelah dikembalikan, terlambat "
                + lama.hitungHariTerlambat() + " hari");

        System.out.println();
        System.out.println("=== Job Sheet 5: Keranjang generic ===");
        Keranjang<Laptop> keranjang = new Keranjang<>(1);
        System.out.println("Tambah " + lap.getNama() + ": " + keranjang.tambah(lap));
        System.out.println("Tambah " + lap2.getNama() + ": " + keranjang.tambah(lap2)
                + " (keranjang penuh: " + keranjang.penuh() + ", sisa ruang: " + keranjang.sisaRuang() + ")");
        for (Laptop l : keranjang) {
            System.out.println("Isi keranjang: " + l.getNama());
        }

        System.out.println();
        cetakUrutan("UrutNama", inventaris.urut(new UrutNama()));
        cetakUrutan("UrutStatusLaluNama", inventaris.urutBawaan());
        cetakUrutan("UrutTahun (tugas mandiri)", inventaris.urut(new UrutTahun()));

        System.out.println();
        System.out.println("=== Pencarian ===");
        System.out.println("cari(\"kabel\"):");
        for (Alat a : inventaris.cari("kabel")) {
            System.out.println("  " + a.laporanRingkas());
        }
        Alat ketemu = inventaris.cariKode("PJ-001");
        System.out.println("cariKode(PJ-001): " + (ketemu != null ? ketemu.getNama() : "tidak ada"));
        Alat tidakAda = inventaris.cariKode("XX-999");
        System.out.println("cariKode(XX-999): " + (tidakAda != null ? tidakAda.getNama() : "tidak ada"));
        System.out.println("tambah kode kembar LP-001: "
                + inventaris.tambah(new Komponen("LP-001", "Kembar", 2024, 1, 1)));

        System.out.println();
        System.out.println("=== Job Sheet 6: aturan bisnis peminjaman ===");
        LayananPeminjaman layanan = new LayananPeminjaman();
        cobaPinjam(layanan, mhs, ptg, lap2);   // laptop tanpa charger
        cobaPinjam(layanan, mhs, ptg, km2);    // komponen dengan stok di bawah minimum
        cobaPinjam(layanan, mhs, ptg, lap);    // laptop yang siap
        cobaPinjam(layanan, mhs, ptg, lap);    // laptop yang sama sekali lagi

        System.out.println("Uji kuota (batas " + Mahasiswa.KUOTA_PEMINJAMAN + " alat):");
        Mahasiswa budi = new Mahasiswa("2205062002", "Budi Hartono", "TRPL");
        for (int i = 1; i <= 4; i++) {
            Komponen kabel = new Komponen("KM-10" + i, "Kabel LAN " + i, 2023, 20, 5);
            cobaPinjam(layanan, budi, ptg, kabel);
        }

        System.out.println();
        System.out.println("=== Job Sheet 6: validasi masukan ===");
        ValidatorAlat validator = new ValidatorAlat();
        int tahunDepan = LocalDate.now().getYear() + 1;
        cobaValidasi(validator, new Komponen("KM-200", "Kabel Baru", 2024, 5, 2));
        cobaValidasi(validator, new Komponen("", "Kabel Tanpa Kode", 2024, 5, 2));
        cobaValidasi(validator, new Komponen("KM-201", "   ", 2024, 5, 2));
        cobaValidasi(validator, new Komponen("KM-202", "Kabel Kuno", 1985, 5, 2));
        cobaValidasi(validator, new Komponen("KM-203", "Kabel Masa Depan", tahunDepan, 5, 2));

        System.out.println();
        System.out.println("=== Job Sheet 6, tugas mandiri: pengembalian dan denda ===");
        System.out.println("Mengembalikan " + lama.getNomorPeminjaman() + " untuk kedua kalinya:");
        cobaKembalikan(lama);
        System.out.println("Denda " + lama.getNomorPeminjaman() + ": Rp" + lama.hitungDenda());

        System.out.println();
        List<Alat> salinanInventaris = inventaris.semuaAlat();
        System.out.println("=== Job Sheet 7: berkas dan serialisasi ===");
        try {
            tulisDenganAman();
            EksporLaporan ekspor = new EksporLaporan();
            ekspor.tulisInventaris("laporan_inventaris.txt", inventaris.semuaAlat());
            ekspor.tulisCSV("laporan_inventaris.csv", inventaris.semuaAlat());
            System.out.println("Laporan teks dan CSV berhasil ditulis.");

            // contoh CSV dengan nama yang mengandung koma dan tanda kutip
            List<Alat> contohKoma = new ArrayList<>();
            contohKoma.add(new Komponen("KM-300", "Kabel, HDMI \"premium\" 3 meter", 2024, 10, 2));
            ekspor.tulisCSV("uji_csv_koma.csv", contohKoma);

            PenyimpanBerkas penyimpan = new PenyimpanBerkas("inventaris.dat");
            penyimpan.simpan(inventaris.semuaAlat());
            List<Alat> hasilMuat = penyimpan.muat();
            System.out.println("Disimpan: " + inventaris.semuaAlat().size()
                    + " alat, dimuat kembali: " + hasilMuat.size() + " alat");
            for (Alat a : hasilMuat) {
                System.out.println("  " + a.deskripsi() + " | " + a.getStatus().getLabel());
            }
        } catch (InvalidClassException e) {
            System.out.println("Berkas inventaris.dat dibuat oleh versi lama aplikasi dan tidak dapat "
                    + "dibaca. Hapus berkas tersebut lalu simpan ulang.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Berkas tidak dapat diproses: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Menyaring koleksi dengan aman ===");
        System.out.println("Jumlah alat sebelum: " + inventaris.semuaAlat().size());
        inventaris.hapusYangTidakSiap();
        System.out.println("Jumlah alat sesudah hapusYangTidakSiap: " + inventaris.semuaAlat().size());

        System.out.println();
        System.out.println("=== Job Sheet 8: basis data dan pola DAO ===");
        if (KoneksiDB.getInstance().ujiKoneksi()) {
            System.out.println("Koneksi berhasil");
            ujiCrud(new AlatDAOMySQL());
        } else {
            System.out.println("Koneksi gagal, periksa MySQL dan pustaka penghubung");
        }

        System.out.println();
        System.out.println("--- Tugas mandiri: sumber data memori, kode pemanggil sama ---");
        ujiCrud(new AlatDAOMemori(salinanInventaris));

        System.out.println();
        System.out.println("=== Job Sheet 6: masukan pengguna ===");
        ujiTangguh();
    }

    private static void cetakUrutan(String judul, List<Alat> hasil) {
        System.out.println("--- " + judul + " ---");
        for (Alat a : hasil) {
            System.out.println(a.laporanRingkas() + " " + a.getTahunPerolehan());
        }
    }

    // sama persis untuk setiap implementasi AlatDAO
    private static void ujiCrud(AlatDAO dao) {
        System.out.println("Sumber terpilih : " + dao.namaSumber());
        try {
            System.out.println("Jumlah alat awal : " + dao.semua().size());

            Laptop uji = new Laptop("LP-999", "Acer Aspire Uji", 2024, 8, true,
                    "SN-UJI-0001", "Lab Pemrograman 1");
            dao.simpan(uji);
            System.out.println("Setelah simpan : " + dao.semua().size());

            Laptop diubah = new Laptop("LP-999", "Acer Aspire Uji (diubah)", 2024, 16, true,
                    "SN-UJI-0001", "Lab Pemrograman 1");
            dao.perbarui(diubah);
            Alat ditemukan = dao.cariKode("LP-999");
            System.out.println("Setelah perbarui : "
                    + (ditemukan != null ? ditemukan.getNama() : "tidak ditemukan"));

            dao.hapus("LP-999");
            System.out.println("Setelah hapus : " + dao.semua().size());
        } catch (KesalahanBasisDataException e) {
            System.out.println(" GAGAL " + e.getMessage());
        }
    }

    private static void cobaPinjam(LayananPeminjaman layanan, Mahasiswa mhs,
                                   Petugas ptg, Alat alat) {
        try {
            Peminjaman p = layanan.pinjam(mhs, ptg, alat, 1);
            System.out.println(" BERHASIL " + p.getNomorPeminjaman());
        } catch (SipalabException e) {
            System.out.println(" DITOLAK " + e.getMessage());
        }
    }

    private static void cobaKembalikan(Peminjaman p) {
        try {
            p.kembalikan();
            System.out.println(" BERHASIL dikembalikan " + p.getNomorPeminjaman());
        } catch (SipalabException e) {
            System.out.println(" DITOLAK " + e.getMessage());
        }
    }

    private static void cobaValidasi(ValidatorAlat validator, Alat alat) {
        try {
            validator.periksa(alat);
            System.out.println(" LOLOS " + alat.getKodeAlat());
        } catch (DataTidakValidException e) {
            System.out.println(" DITOLAK [" + e.getNamaKolom() + "] " + e.getMessage());
        }
    }

    public static void tulisDenganAman() throws IOException {
        try (FileWriter tulis = new FileWriter("uji_aman.txt", StandardCharsets.UTF_8)) {
            tulis.write("Baris ini pasti tersimpan.");
        }
        // aliran ditutup otomatis di sini
    }

    public static void ujiTangguh() {
        Scanner masukan = new Scanner(System.in);
        System.out.print("Masukkan tahun perolehan: ");
        try {
            int tahun = Integer.parseInt(masukan.nextLine());
            System.out.println("Tahun tercatat: " + tahun);
        } catch (NumberFormatException e) {
            System.out.println("Tahun harus berupa angka, contoh 2024.");
        }
    }
}
