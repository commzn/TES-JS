package model;

public class Laptop extends Alat {

    private int ramGB;
    private boolean chargerLengkap;

    public Laptop(String kodeAlat, String nama, int tahunPerolehan,
                  int ramGB, boolean chargerLengkap) {
        super(kodeAlat, nama, tahunPerolehan);
        this.ramGB = ramGB;
        this.chargerLengkap = chargerLengkap;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " RAM " + ramGB + " GB";
    }

    @Override
    public boolean siapDipinjam() {
        return chargerLengkap;
    }
}
