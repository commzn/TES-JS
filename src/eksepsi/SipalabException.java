package eksepsi;

public class SipalabException extends Exception {

    private static final long serialVersionUID = 1L;

    public SipalabException(String pesan) {
        super(pesan);
    }

    // konstruktor kedua membawa penyebab aslinya
    public SipalabException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
