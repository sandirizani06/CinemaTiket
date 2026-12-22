package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Pelanggan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PelangganDao {

    public boolean simpan(Pelanggan pelanggan) {

        String sql = "INSERT INTO pelanggan "
                + "(id_pelanggan, nama, username, email, no_telepon) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "nama = VALUES(nama), "
                + "username = VALUES(username), "
                + "email = VALUES(email), "
                + "no_telepon = VALUES(no_telepon)";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                statement.setString(1, pelanggan.getIdPengguna());
                statement.setString(2, pelanggan.getNama());
                statement.setString(3, pelanggan.getUsername());
                statement.setString(4, pelanggan.getEmail());
                statement.setString(5, pelanggan.getNomorTelepon());

                statement.executeUpdate();

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data pelanggan!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
