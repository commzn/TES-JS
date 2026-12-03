import java.time.LocalDate;
import model.*;

public class Main {
    public static void main(String[] args) {
        Laptop lap = new Laptop("LP-002", "Lenovo ThinkPad", 2023, 16, true,
                "SN-LP002-8841", "Lab Pemrograman 2");
        Proyektor pro = new Proyektor("PJ-003", "Epson EB-X51", 2022, 3300, 1200,
                "SN-PJ003-5520", "Ruang Kelas B3");
        AlatUkur ukur = new AlatUkur("AU-004", "Multimeter Fluke", 2020,
                "volt", LocalDate.of(2024, 3, 10));

        System.out.println(lap.deskripsi() + " | siap: " + lap.siapDipinjam());
        System.out.println(lap.ringkasanLacak());
        System.out.println(pro.deskripsi() + " | siap: " + pro.siapDipinjam());
        System.out.println(pro.ringkasanLacak());
        System.out.println(ukur.deskripsi() + " | siap: " + ukur.siapDipinjam());
        System.out.println(ukur.statusKalibrasi());

        // Tugas mandiri: interface BisaDibawaKeluar (hanya Laptop)
        System.out.println(lap.catatanBawaKeluar());
    }
}
