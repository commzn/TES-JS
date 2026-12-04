package basisdata;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import eksepsi.KesalahanBasisDataException;
import model.*;

public class AlatDAOMySQL implements AlatDAO {

    private Connection koneksi() throws SQLException {
        return KoneksiDB.getInstance().getKoneksi();
    }

    @Override
    public void simpan(Alat alat) throws KesalahanBasisDataException {
        String sql = """
                INSERT INTO alat (kode_alat, nama, jenis, tahun_perolehan, status,
                    ram_gb, charger_lengkap, lumen, jam_pakai_lampu, satuan,
                    kalibrasi_terakhir, jumlah_stok, jumlah_minimum,
                    nomor_seri, lokasi_terakhir)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, alat.getKodeAlat());
            ps.setString(2, alat.getNama());
            ps.setString(3, alat.jenis());
            ps.setInt(4, alat.getTahunPerolehan());
            ps.setString(5, alat.getStatus().name());
            isiKolomKhusus(ps, alat, 6);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new KesalahanBasisDataException(
                    "Gagal menyimpan alat " + alat.getKodeAlat(), e);
        }
    }

    @Override
    public void perbarui(Alat alat) throws KesalahanBasisDataException {
        String sql = """
                UPDATE alat SET nama = ?, jenis = ?, tahun_perolehan = ?, status = ?,
                    ram_gb = ?, charger_lengkap = ?, lumen = ?, jam_pakai_lampu = ?,
                    satuan = ?, kalibrasi_terakhir = ?, jumlah_stok = ?,
                    jumlah_minimum = ?, nomor_seri = ?, lokasi_terakhir = ?
                WHERE kode_alat = ?
                """;
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, alat.getNama());
            ps.setString(2, alat.jenis());
            ps.setInt(3, alat.getTahunPerolehan());
            ps.setString(4, alat.getStatus().name());
            isiKolomKhusus(ps, alat, 5);
            ps.setString(15, alat.getKodeAlat());
            if (ps.executeUpdate() == 0) {
                throw new KesalahanBasisDataException(
                        "Alat " + alat.getKodeAlat() + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException(
                    "Gagal memperbarui alat " + alat.getKodeAlat(), e);
        }
    }

    @Override
    public void hapus(String kodeAlat) throws KesalahanBasisDataException {
        String sql = "DELETE FROM alat WHERE kode_alat = ?";
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, kodeAlat);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new KesalahanBasisDataException(
                    "Gagal menghapus alat " + kodeAlat, e);
        }
    }

    @Override
    public Alat cariKode(String kodeAlat) throws KesalahanBasisDataException {
        String sql = "SELECT * FROM alat WHERE kode_alat = ?";
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, kodeAlat);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bentukAlat(rs) : null;
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException(
                    "Gagal mencari alat " + kodeAlat, e);
        }
    }

    @Override
    public List<Alat> semua() throws KesalahanBasisDataException {
        String sql = "SELECT * FROM alat ORDER BY kode_alat";
        List<Alat> hasil = new ArrayList<>();
        try (PreparedStatement ps = koneksi().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(bentukAlat(rs));
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal membaca daftar alat", e);
        }
        return hasil;
    }

    // versi benar: nilai dikirim terpisah lewat PreparedStatement
    public List<Alat> cariNama(String masukan) throws KesalahanBasisDataException {
        String sql = "SELECT * FROM alat WHERE nama = ?";
        List<Alat> hasil = new ArrayList<>();
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, masukan);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) { hasil.add(bentukAlat(rs)); }
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal mencari alat", e);
        }
        return hasil;
    }

    @Override
    public String namaSumber() {
        return "MySQL (basis data sipalab)";
    }

    // mengubah satu baris ResultSet menjadi objek turunan yang tepat
    private Alat bentukAlat(ResultSet rs) throws SQLException {
        String kode = rs.getString("kode_alat");
        String nama = rs.getString("nama");
        String jenis = rs.getString("jenis");
        int tahun = rs.getInt("tahun_perolehan");

        Alat alat = switch (jenis) {
            case "Laptop" -> new Laptop(kode, nama, tahun,
                    rs.getInt("ram_gb"), rs.getBoolean("charger_lengkap"),
                    rs.getString("nomor_seri"), rs.getString("lokasi_terakhir"));
            case "Proyektor" -> new Proyektor(kode, nama, tahun,
                    rs.getInt("lumen"), rs.getInt("jam_pakai_lampu"),
                    rs.getString("nomor_seri"), rs.getString("lokasi_terakhir"));
            case "Alat Ukur" -> {
                Date kalibrasi = rs.getDate("kalibrasi_terakhir");
                if (kalibrasi == null) {
                    throw new SQLException("Tanggal kalibrasi alat ukur " + kode + " kosong");
                }
                yield new AlatUkur(kode, nama, tahun,
                        rs.getString("satuan"), kalibrasi.toLocalDate());
            }
            case "Komponen" -> new Komponen(kode, nama, tahun,
                    rs.getInt("jumlah_stok"), rs.getInt("jumlah_minimum"));
            default -> throw new SQLException("Jenis alat tidak dikenal: " + jenis);
        };
        alat.setStatus(StatusAlat.valueOf(rs.getString("status")));
        return alat;
    }

    /*
     * Mengisi sepuluh kolom yang hanya dimiliki jenis tertentu, mulai dari
     * parameter ke-awal. Semua diisi NULL lebih dulu, lalu ditimpa nilai milik
     * jenis alat yang sebenarnya. Pencocokan tipe di sini hanya menerjemahkan
     * objek ke kolom tabel, bukan menentukan perilaku bisnis.
     */
    private void isiKolomKhusus(PreparedStatement ps, Alat alat, int awal) throws SQLException {
        int[] tipe = {Types.INTEGER, Types.BOOLEAN, Types.INTEGER, Types.INTEGER,
                Types.VARCHAR, Types.DATE, Types.INTEGER, Types.INTEGER,
                Types.VARCHAR, Types.VARCHAR};
        for (int i = 0; i < tipe.length; i++) {
            ps.setNull(awal + i, tipe[i]);
        }
        if (alat instanceof Laptop l) {
            ps.setInt(awal, l.getRamGB());
            ps.setBoolean(awal + 1, l.isChargerLengkap());
        } else if (alat instanceof Proyektor p) {
            ps.setInt(awal + 2, p.getLumen());
            ps.setInt(awal + 3, p.getJamPakaiLampu());
        } else if (alat instanceof AlatUkur u) {
            ps.setString(awal + 4, u.getSatuan());
            ps.setDate(awal + 5, Date.valueOf(u.getKalibrasiTerakhir()));
        } else if (alat instanceof Komponen k) {
            ps.setInt(awal + 6, k.getJumlahStok());
            ps.setInt(awal + 7, k.getJumlahMinimum());
        }
        if (alat instanceof Terlacak t) {
            ps.setString(awal + 8, t.nomorSeri());
            ps.setString(awal + 9, t.lokasiTerakhir());
        }
    }
}
