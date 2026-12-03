package layanan;

import java.util.ArrayList;
import java.util.List;
import model.Alat;
import model.Kalibrasiable;

public class InventarisLab {

    private final List<Alat> daftarAlat = new ArrayList<>();

    public void tambah(Alat alat) {
        daftarAlat.add(alat);
    }

    public List<Alat> semuaAlat() {
        return daftarAlat;
    }

    public void cetakStatus() {
        for (Alat a : daftarAlat) {
            System.out.println(a.laporanRingkas());
        }
    }

    // instanceof dipakai hanya untuk menyaring kemampuan tambahan (Kalibrasiable)
    public void cetakJadwalKalibrasi() {
        for (Alat a : daftarAlat) {
            if (a instanceof Kalibrasiable k) {
                System.out.println(a.getNama() + " -> " + k.statusKalibrasi());
            }
        }
    }

    /*
     * Kedua method di bawah tidak perlu mengetahui jenis alat karena
     * siapDipinjam() sudah dimiliki semua Alat sebagai method abstract.
     * Saat program berjalan, dynamic binding memilih sendiri versi milik
     * Laptop, Proyektor, AlatUkur, atau Komponen. Jenis alat baru pun
     * langsung didukung tanpa mengubah kedua method ini.
     */
    public int hitungSiapDipinjam() {
        int jumlah = 0;
        for (Alat a : daftarAlat) {
            if (a.siapDipinjam()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public List<Alat> daftarTidakSiap() {
        List<Alat> hasil = new ArrayList<>();
        for (Alat a : daftarAlat) {
            if (!a.siapDipinjam()) {
                hasil.add(a);
            }
        }
        return hasil;
    }
}
