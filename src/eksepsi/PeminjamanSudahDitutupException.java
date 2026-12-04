package eksepsi;

import java.time.LocalDate;

public class PeminjamanSudahDitutupException extends SipalabException {

    private static final long serialVersionUID = 1L;

    public PeminjamanSudahDitutupException(String nomorPeminjaman, LocalDate tanggalKembaliPertama) {
        super("Peminjaman " + nomorPeminjaman + " sudah ditutup karena alatnya dikembalikan pada "
                + tanggalKembaliPertama + ". Pengembalian tidak dapat dicatat dua kali.");
    }
}
