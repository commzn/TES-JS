package basisdata;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class DAOFactory {

    public enum Sumber { MYSQL, MEMORI }

    private DAOFactory() { }

    public static AlatDAO buatAlatDAO(Sumber sumber) {
        return switch (sumber) {
            case MYSQL -> new AlatDAOMySQL();
            case MEMORI -> new AlatDAOMemori(dataContoh());
        };
    }

    // sepuluh alat contoh, sama dengan isi sql/sipalab_alat_saja.sql
    private static List<Alat> dataContoh() {
        List<Alat> data = new ArrayList<>();
        data.add(new Laptop("LP-001", "Lenovo ThinkPad T14", 2023, 16, true, "SN-LP001-1102", "Lab Pemrograman 1"));
        data.add(new Laptop("LP-002", "Asus VivoBook 14", 2024, 8, false, "SN-LP002-8841", "Lab Pemrograman 2"));
        data.add(new Laptop("LP-003", "HP ProBook 450", 2022, 16, true, "SN-LP003-3307", "Lab Pemrograman 1"));
        data.add(new Proyektor("PJ-001", "Epson EB-X51", 2022, 3300, 2450, "SN-PJ001-5520", "Ruang Kelas B3"));
        data.add(new Proyektor("PJ-002", "BenQ MS550", 2023, 3600, 1200, "SN-PJ002-7733", "Ruang Kelas B1"));
        data.add(new AlatUkur("AU-001", "Multimeter Fluke 117", 2020, "volt", LocalDate.of(2024, 3, 10)));
        data.add(new AlatUkur("AU-002", "Osiloskop Rigol DS1054Z", 2021, "hertz", LocalDate.now().minusMonths(3)));
        data.add(new Komponen("KM-001", "Kabel HDMI 2 meter", 2021, 12, 5));
        data.add(new Komponen("KM-002", "Adaptor USB-C ke HDMI", 2022, 3, 5));
        data.add(new Komponen("KM-003", "Kabel LAN Cat6 3 meter", 2023, 8, 3));
        return data;
    }
}
