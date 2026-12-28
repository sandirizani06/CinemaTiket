package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Studio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudioDao {

    public boolean simpan(Studio studio) {

        String sql = "INSERT INTO studio "
                + "(id_studio, nama_studio) "
                + "VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "nama_studio = VALUES(nama_studio)";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                statement.setString(1, studio.getIdStudio());
                statement.setString(2, studio.getNamaStudio());

                statement.executeUpdate();

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data studio!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
