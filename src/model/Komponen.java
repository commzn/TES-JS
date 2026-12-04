package model;

public class Komponen extends Alat {

    private static final long serialVersionUID = 1L;

    private int jumlahStok;
    private int jumlahMinimum;

    public Komponen(String kodeAlat, String nama, int tahunPerolehan,
                    int jumlahStok, int jumlahMinimum) {
        super(kodeAlat, nama, tahunPerolehan);
        this.jumlahStok = jumlahStok;
        this.jumlahMinimum = jumlahMinimum;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " stok " + jumlahStok;
    }

    // siap dipinjam apabila stok masih lebih besar daripada batas minimum
    @Override
    public boolean siapDipinjam() {
        return jumlahStok > jumlahMinimum;
    }

    public int getJumlahStok() {
        return jumlahStok;
    }

    public int getJumlahMinimum() {
        return jumlahMinimum;
    }

    @Override
    public String jenis() {
        return "Komponen";
    }
}
