package model;

/*
 * Alasan pemilihan interface BisaDibawaKeluar:
 * Kemampuan dipinjam ke luar kampus bukan jenis alat, melainkan kemampuan
 * tambahan, sehingga lebih tepat berupa interface daripada method di kelas Alat.
 * Interface ini hanya dipasang pada Laptop, karena laptop bersifat portabel dan
 * lazim dipakai mahasiswa untuk tugas di luar kampus.
 * Proyektor tidak dipasangi karena terpasang tetap di ruang kelas, dan AlatUkur
 * tidak dipasangi karena peka terhadap guncangan serta harus tetap dalam
 * lemari laboratorium. Jika dipasang pada semua kelas, interface ini tidak lagi
 * membedakan apa pun dan menyesatkan pembaca kode.
 */
public interface BisaDibawaKeluar {

    boolean izinBawaKeluar();

    int batasHariBawaKeluar();

    default String catatanBawaKeluar() {
        if (izinBawaKeluar()) {
            return "BOLEH dibawa keluar kampus maksimal " + batasHariBawaKeluar() + " hari";
        }
        return "TIDAK BOLEH dibawa keluar kampus";
    }
}
