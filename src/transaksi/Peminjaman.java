package transaksi;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import eksepsi.PeminjamanSudahDitutupException;
import model.Alat;
import model.Mahasiswa;
import model.Petugas;
import model.StatusAlat;

public class Peminjaman {

    private static final int BATAS_HARI_PINJAM = 7;
    private static final long TARIF_DENDA_PER_HARI = 2000;

    private final String nomorPeminjaman;
    private final LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;

    // ASOSIASI: mahasiswa dan petugas hidup mandiri, hanya dirujuk
    private final Mahasiswa peminjam;
    private final Petugas penyetuju;

    // KOMPOSISI: detail dibuat di dalam kelas ini dan ikut lenyap bersamanya
    private final List<DetailPeminjaman> detail = new ArrayList<>();

    public Peminjaman(String nomorPeminjaman, Mahasiswa peminjam, Petugas penyetuju) {
        this(nomorPeminjaman, peminjam, penyetuju, LocalDate.now());
    }

    // konstruktor tambahan agar tanggal pinjam dapat diatur untuk data uji
    public Peminjaman(String nomorPeminjaman, Mahasiswa peminjam, Petugas penyetuju,
                      LocalDate tanggalPinjam) {
        this.nomorPeminjaman = nomorPeminjaman;
        this.peminjam = peminjam;
        this.penyetuju = penyetuju;
        this.tanggalPinjam = tanggalPinjam;
    }

    public void tambahDetail(Alat alat, int jumlah) {
        detail.add(new DetailPeminjaman(alat, jumlah));
    }

    public List<DetailPeminjaman> getDetail() {
        return Collections.unmodifiableList(detail);
    }

    public int totalItem() {
        int total = 0;
        for (DetailPeminjaman d : detail) {
            total += d.getJumlah();
        }
        return total;
    }

    // mencatat pengembalian pada tanggal hari ini; hanya boleh satu kali
    public void kembalikan() throws PeminjamanSudahDitutupException {
        if (tanggalKembali != null) {
            throw new PeminjamanSudahDitutupException(nomorPeminjaman, tanggalKembali);
        }
        this.tanggalKembali = LocalDate.now();
        for (DetailPeminjaman d : detail) {
            d.getAlat().setStatus(StatusAlat.TERSEDIA);
        }
    }

    public boolean sudahKembali() {
        return tanggalKembali != null;
    }

    // tarif dua ribu rupiah per hari keterlambatan
    public long hitungDenda() {
        return hitungHariTerlambat() * TARIF_DENDA_PER_HARI;
    }

    // Tugas mandiri 2: selisih hari di atas batas tujuh hari sejak tanggal pinjam.
    // Jika belum dikembalikan, dihitung sampai hari ini.
    public long hitungHariTerlambat() {
        LocalDate acuan = (tanggalKembali != null) ? tanggalKembali : LocalDate.now();
        long lamaPinjam = ChronoUnit.DAYS.between(tanggalPinjam, acuan);
        return Math.max(0, lamaPinjam - BATAS_HARI_PINJAM);
    }

    public String getNomorPeminjaman() {
        return nomorPeminjaman;
    }

    public Mahasiswa getPeminjam() {
        return peminjam;
    }

    public Petugas getPenyetuju() {
        return penyetuju;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }
}
