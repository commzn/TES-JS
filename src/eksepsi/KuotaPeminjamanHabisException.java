package eksepsi;

public class KuotaPeminjamanHabisException extends SipalabException {

    private static final long serialVersionUID = 1L;

    public KuotaPeminjamanHabisException(String nama, int kuota) {
        super("Kuota peminjaman " + nama + " sudah penuh, batasnya "
                + kuota + " alat.");
    }
}
