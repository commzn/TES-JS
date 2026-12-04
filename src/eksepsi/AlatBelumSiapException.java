package eksepsi;

public class AlatBelumSiapException extends SipalabException {

    private static final long serialVersionUID = 1L;

    public AlatBelumSiapException(String kodeAlat, String alasan) {
        super("Alat " + kodeAlat + " belum siap dipinjam. " + alasan);
    }
}
