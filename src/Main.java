import java.time.LocalDate;
import layanan.InventarisLab;
import model.*;

public class Main {
    public static void main(String[] args) {
        InventarisLab inventaris = new InventarisLab();

        inventaris.tambah(new Laptop("LP-001", "Lenovo ThinkPad T14", 2023, 16, true,
                "SN-LP001-1102", "Lab Pemrograman 1"));
        inventaris.tambah(new Laptop("LP-002", "Asus VivoBook 14", 2024, 8, false,
                "SN-LP002-8841", "Lab Pemrograman 2"));
        inventaris.tambah(new Proyektor("PJ-001", "Epson EB-X51", 2022, 3300, 1200,
                "SN-PJ001-5520", "Ruang Kelas B3"));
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
        System.out.println("=== Tugas mandiri ===");
        System.out.println("Jumlah alat siap dipinjam: " + inventaris.hitungSiapDipinjam());
        System.out.println("Alat yang belum siap:");
        for (Alat a : inventaris.daftarTidakSiap()) {
            System.out.println("- " + a.getNama());
        }
    }
}
