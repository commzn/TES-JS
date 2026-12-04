package layanan;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Alat;
import model.Kalibrasiable;
import pembanding.UrutStatusLaluNama;

public class InventarisLab {

    /*
     * Map dengan kunci kode alat dipilih daripada List karena pencarian
     * berdasarkan kode cukup satu langkah lewat get(kode), tanpa menelusuri
     * seluruh isi seperti pada List. Map juga menjamin kode tidak kembar,
     * dan LinkedHashMap menjaga urutan masuk data.
     */
    private final Map<String, Alat> daftarAlat = new LinkedHashMap<>();

    // false apabila kode alat sudah terdaftar
    public boolean tambah(Alat alat) {
        return daftarAlat.putIfAbsent(alat.getKodeAlat(), alat) == null;
    }

    // mengganti seluruh isi inventaris dengan data baru dari sumber penyimpanan
    public void muatUlang(List<Alat> baru) {
        daftarAlat.clear();
        for (Alat a : baru) {
            daftarAlat.put(a.getKodeAlat(), a);
        }
    }

    public List<Alat> semuaAlat() {
        return new ArrayList<>(daftarAlat.values());
    }

    public void cetakStatus() {
        for (Alat a : daftarAlat.values()) {
            System.out.println(a.laporanRingkas());
        }
    }

    // instanceof dipakai hanya untuk menyaring kemampuan tambahan (Kalibrasiable)
    public void cetakJadwalKalibrasi() {
        for (Alat a : daftarAlat.values()) {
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
        for (Alat a : daftarAlat.values()) {
            if (a.siapDipinjam()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public List<Alat> daftarTidakSiap() {
        List<Alat> hasil = new ArrayList<>();
        for (Alat a : daftarAlat.values()) {
            if (!a.siapDipinjam()) {
                hasil.add(a);
            }
        }
        return hasil;
    }

    // bekerja pada salinan, sehingga urutan asli inventaris tidak berubah
    public List<Alat> urut(Comparator<Alat> pembanding) {
        List<Alat> salinan = new ArrayList<>(daftarAlat.values());
        salinan.sort(pembanding);
        return salinan;
    }

    public List<Alat> urutBawaan() {
        return urut(new UrutStatusLaluNama());
    }

    // removeIf aman karena penelusuran dan penghapusan ditangani koleksinya sendiri
    public void hapusYangTidakSiap() {
        daftarAlat.values().removeIf(a -> !a.siapDipinjam());
    }

    public List<Alat> cari(String kata) {
        String k = kata.toLowerCase();
        List<Alat> hasil = new ArrayList<>();
        for (Alat a : daftarAlat.values()) {
            if (a.getNama().toLowerCase().contains(k)
                    || a.getKodeAlat().toLowerCase().contains(k)) {
                hasil.add(a);
            }
        }
        return hasil;
    }

    // menghasilkan null apabila kode tidak ditemukan
    public Alat cariKode(String kode) {
        return daftarAlat.get(kode);
    }
}
