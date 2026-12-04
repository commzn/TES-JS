package gui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Alat;

public class ModelTabelAlat extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private static final String[] JUDUL = {
        "Kode", "Nama", "Jenis", "Tahun", "Status", "Siap Dipinjam"
    };

    private transient List<Alat> data = new ArrayList<>();

    public void muat(List<Alat> baru) {
        this.data = new ArrayList<>(baru);
        fireTableDataChanged();
    }

    public Alat barisKe(int baris) {
        return (baris >= 0 && baris < data.size()) ? data.get(baris) : null;
    }

    @Override public int getRowCount() { return data.size(); }

    @Override public int getColumnCount() { return JUDUL.length; }

    @Override public String getColumnName(int kolom) { return JUDUL[kolom]; }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Alat a = data.get(baris);
        return switch (kolom) {
            case 0 -> a.getKodeAlat();
            case 1 -> a.getNama();
            case 2 -> a.jenis();
            case 3 -> a.getTahunPerolehan();
            case 4 -> a.getStatus().getLabel();
            case 5 -> a.siapDipinjam() ? "Ya" : "Tidak";
            default -> "";
        };
    }

    @Override
    public boolean isCellEditable(int baris, int kolom) { return false; }
}
