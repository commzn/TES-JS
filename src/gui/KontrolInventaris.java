package gui;

import java.util.List;
import basisdata.AlatDAO;
import eksepsi.AlatSedangDipinjamException;
import eksepsi.DataTidakValidException;
import eksepsi.SipalabException;
import layanan.InventarisLab;
import layanan.ValidatorAlat;
import model.Alat;

public class KontrolInventaris {

    private final AlatDAO dao;
    private final InventarisLab inventaris;
    private final ValidatorAlat validator = new ValidatorAlat();

    public KontrolInventaris(AlatDAO dao, InventarisLab inventaris) {
        this.dao = dao;
        this.inventaris = inventaris;
    }

    public void muatDariSumber() throws SipalabException {
        inventaris.muatUlang(dao.semua());
    }

    public List<Alat> daftarTampil() { return inventaris.urutBawaan(); }

    public List<Alat> cari(String kata) {
        if (kata == null || kata.isBlank()) { return daftarTampil(); }
        return inventaris.cari(kata.trim());
    }

    public int jumlahTotal() { return inventaris.semuaAlat().size(); }

    public int jumlahSiap() { return inventaris.hitungSiapDipinjam(); }

    public String namaSumber() { return dao.namaSumber(); }

    // seluruh pemeriksaan masukan berada di sini, bukan di kelas view
    public void periksa(Alat alat) throws DataTidakValidException {
        validator.periksa(alat);
        if (inventaris.cariKode(alat.getKodeAlat()) != null) {
            throw new DataTidakValidException("Kode alat",
                    "Kode alat " + alat.getKodeAlat() + " sudah terdaftar.");
        }
    }

    public void tambah(Alat alat) throws SipalabException {
        periksa(alat);
        dao.simpan(alat);
        muatDariSumber();
    }

    public void hapus(String kodeAlat) throws SipalabException {
        Alat alat = inventaris.cariKode(kodeAlat);
        if (alat != null && alat.getStatus().sedangDiluar()) {
            throw new AlatSedangDipinjamException(kodeAlat);
        }
        dao.hapus(kodeAlat);
        muatDariSumber();
    }
}
