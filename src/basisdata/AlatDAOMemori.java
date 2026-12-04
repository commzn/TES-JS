package basisdata;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import eksepsi.KesalahanBasisDataException;
import model.Alat;

/*
 * Implementasi tanpa basis data: data disimpan di dalam Map berkunci kode alat.
 * Kode pemanggil dapat dipakai persis sama untuk AlatDAOMySQL maupun kelas ini,
 * karena pemanggil hanya mengenal antarmuka AlatDAO, bukan kelas konkretnya.
 * Kedua kelas memenuhi kontrak yang sama, dan Java memilih versi method milik
 * objek yang sebenarnya saat program berjalan (dynamic binding). Jadi mengganti
 * cara penyimpanan cukup dengan mengubah satu baris pembuatan objek.
 */
public class AlatDAOMemori implements AlatDAO {

    private final Map<String, Alat> data = new LinkedHashMap<>();

    public AlatDAOMemori() { }

    // memuat data awal tanpa melalui simpan()
    public AlatDAOMemori(List<Alat> dataAwal) {
        for (Alat a : dataAwal) {
            data.put(a.getKodeAlat(), a);
        }
    }

    @Override
    public void simpan(Alat alat) throws KesalahanBasisDataException {
        if (data.putIfAbsent(alat.getKodeAlat(), alat) != null) {
            throw new KesalahanBasisDataException(
                    "Gagal menyimpan alat " + alat.getKodeAlat() + ", kodenya sudah terdaftar.");
        }
    }

    @Override
    public void perbarui(Alat alat) throws KesalahanBasisDataException {
        if (!data.containsKey(alat.getKodeAlat())) {
            throw new KesalahanBasisDataException(
                    "Alat " + alat.getKodeAlat() + " tidak ditemukan.");
        }
        data.put(alat.getKodeAlat(), alat);
    }

    @Override
    public void hapus(String kodeAlat) {
        data.remove(kodeAlat);
    }

    @Override
    public Alat cariKode(String kodeAlat) {
        return data.get(kodeAlat);
    }

    @Override
    public List<Alat> semua() {
        return new ArrayList<>(data.values());
    }

    @Override
    public String namaSumber() {
        return "Memori (Map di dalam program)";
    }
}
