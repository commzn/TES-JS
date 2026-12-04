import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import basisdata.*;
import gui.*;
import layanan.InventarisLab;

public class AplikasiSIPALAB {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Tema bawaan sistem tidak dapat dipakai");
        }
        DAOFactory.Sumber sumber = pilihSumber();
        SwingUtilities.invokeLater(() -> {
            AlatDAO dao = DAOFactory.buatAlatDAO(sumber);
            KontrolInventaris kontrol =
                    new KontrolInventaris(dao, new InventarisLab());
            new JendelaUtama(kontrol).setVisible(true);
        });
    }

    // MySQL dipakai bila tersambung; bila tidak, memakai data contoh di memori
    private static DAOFactory.Sumber pilihSumber() {
        if (KoneksiDB.getInstance().ujiKoneksi()) {
            return DAOFactory.Sumber.MYSQL;
        }
        System.err.println("MySQL tidak tersambung, aplikasi memakai data contoh di memori.");
        return DAOFactory.Sumber.MEMORI;
    }
}
