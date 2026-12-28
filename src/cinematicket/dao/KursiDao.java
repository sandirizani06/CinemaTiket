package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Kursi;
import cinematicket.model.Studio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class KursiDao {

    public boolean simpan(Studio studio) {

        String sql = "INSERT INTO kursi "
                + "(id_studio, nomor_kursi) "
                + "VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "nomor_kursi = VALUES(nomor_kursi)";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            koneksi.setAutoCommit(false);

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                for (Kursi kursi : studio.getDaftarKursi()) {

                    statement.setString(1, studio.getIdStudio());
                    statement.setString(2, kursi.getNomorKursi());

                    statement.executeUpdate();
                }

                koneksi.commit();
                return true;

            } catch (SQLException e) {

                koneksi.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data kursi!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
