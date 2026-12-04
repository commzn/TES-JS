package eksepsi;

public class AlatSedangDipinjamException extends SipalabException {

    private static final long serialVersionUID = 1L;

    public AlatSedangDipinjamException(String kodeAlat) {
        super("Alat " + kodeAlat
                + " sedang dipinjam dan belum dikembalikan.");
    }
}
