import java.time.LocalDate;
import layanan.InventarisLab;
import model.*;
import transaksi.DetailPeminjaman;
import transaksi.Peminjaman;

public class Main {
    public static void main(String[] args) {
        InventarisLab inventaris = new InventarisLab();

        Laptop lap = new Laptop("LP-001", "Lenovo ThinkPad T14", 2023, 16, true,
                "SN-LP001-1102", "Lab Pemrograman 1");
        Proyektor pro = new Proyektor("PJ-001", "Epson EB-X51", 2022, 3300, 1200,
                "SN-PJ001-5520", "Ruang Kelas B3");

        inventaris.tambah(lap);
        inventaris.tambah(new Laptop("LP-002", "Asus VivoBook 14", 2024, 8, false,
                "SN-LP002-8841", "Lab Pemrograman 2"));
        inventaris.tambah(pro);
        inventaris.tambah(new Proyektor("PJ-002", "BenQ MS550", 2023, 3600, 2450,
                "SN-PJ002-7733", "Ruang Kelas B1"));
        inventaris.tambah(new AlatUkur("AU-001", "Multimeter Fluke 117", 2020,
                "volt", LocalDate.of(2024, 3, 10)));
        inventaris.tambah(new AlatUkur("AU-002", "Osiloskop Rigol", 2021,
                "hertz", LocalDate.now().minusMonths(4)));
        inventaris.tambah(new Komponen("KM-001", "Kabel HDMI 2 meter", 2021, 12, 5));
        inventaris.tambah(new Komponen("KM-002", "Adaptor USB-C ke HDMI", 2022, 3, 5));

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
        pinjam.kembalikan();
        System.out.println(pinjam.getNomorPeminjaman() + " dikembalikan hari ini, terlambat "
                + pinjam.hitungHariTerlambat() + " hari");

        Peminjaman lama = new Peminjaman("PJM-0002", mhs, ptg, LocalDate.now().minusDays(10));
        lama.tambahDetail(lap, 1);
        System.out.println(lama.getNomorPeminjaman() + " dipinjam 10 hari lalu, belum kembali, terlambat "
                + lama.hitungHariTerlambat() + " hari");
        lama.kembalikan();
        System.out.println(lama.getNomorPeminjaman() + " setelah dikembalikan, terlambat "
                + lama.hitungHariTerlambat() + " hari");
    }
}
