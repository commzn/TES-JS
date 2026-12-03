import java.time.LocalDate;
import model.Alat;
import model.AlatUkur;
import model.Laptop;
import model.Proyektor;

public class Main {
    public static void main(String[] args) {
        Alat umum = new Alat("AL-001", "Kabel HDMI", 2021);
        Laptop lap = new Laptop("LP-002", "Lenovo ThinkPad", 2023, 16, false);
        Proyektor pro = new Proyektor("PJ-003", "Epson EB-X51", 2022, 3300, 2450);

        System.out.println(umum.deskripsi() + " | siap: " + umum.siapDipinjam());
        System.out.println(lap.deskripsi() + " | siap: " + lap.siapDipinjam());
        System.out.println(pro.deskripsi() + " | siap: " + pro.siapDipinjam());

        // Tugas mandiri: dua objek AlatUkur (baru dikalibrasi dan sudah kedaluwarsa)
        AlatUkur ukurBaru = new AlatUkur("AU-001", "Multimeter Fluke 117", 2020,
                "Volt", LocalDate.now().minusMonths(6));
        AlatUkur ukurLama = new AlatUkur("AU-002", "Osiloskop Rigol DS1054Z", 2021,
                "Hertz", LocalDate.now().minusMonths(18));

        System.out.println(ukurBaru.deskripsi() + " | siap: " + ukurBaru.siapDipinjam());
        System.out.println(ukurLama.deskripsi() + " | siap: " + ukurLama.siapDipinjam());
    }
}
