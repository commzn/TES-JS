package model;

public class Proyektor extends Alat {

    private int lumen;
    private int jamPakaiLampu;

    public Proyektor(String kodeAlat, String nama, int tahunPerolehan,
                     int lumen, int jamPakaiLampu) {
        super(kodeAlat, nama, tahunPerolehan);
        this.lumen = lumen;
        this.jamPakaiLampu = jamPakaiLampu;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " " + lumen + " lumen";
    }

    // siap dipinjam apabila jam pakai lampu tidak melebihi 2000
    @Override
    public boolean siapDipinjam() {
        return jamPakaiLampu <= 2000;
    }
}
