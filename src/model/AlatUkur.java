package model;

import java.time.LocalDate;

public class AlatUkur extends Alat {

    private String satuan;
    private LocalDate kalibrasiTerakhir;

    public AlatUkur(String kodeAlat, String nama, int tahunPerolehan,
                    String satuan, LocalDate kalibrasiTerakhir) {
        super(kodeAlat, nama, tahunPerolehan);
        this.satuan = satuan;
        this.kalibrasiTerakhir = kalibrasiTerakhir;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " satuan " + satuan
                + ", kalibrasi terakhir " + kalibrasiTerakhir;
    }

    // siap dipinjam apabila kalibrasi terakhir belum lewat 12 bulan dari hari ini
    @Override
    public boolean siapDipinjam() {
        LocalDate batas = kalibrasiTerakhir.plusMonths(12);
        return !LocalDate.now().isAfter(batas);
    }
}
