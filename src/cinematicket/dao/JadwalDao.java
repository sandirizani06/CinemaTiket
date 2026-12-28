package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Jadwal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JadwalDao {

    public boolean simpan(Jadwal jadwal) {

        String sql = "INSERT INTO jadwal "
                + "(id_jadwal, id_film, id_studio, tanggal, jam_tayang) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "id_film = VALUES(id_film), "
                + "id_studio = VALUES(id_studio), "
                + "tanggal = VALUES(tanggal), "
                + "jam_tayang = VALUES(jam_tayang)";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                statement.setString(1, jadwal.getIdJadwal());
                statement.setString(2, jadwal.getFilm().getIdFilm());
                statement.setString(3, jadwal.getStudio().getIdStudio());
                statement.setDate(4,
                        java.sql.Date.valueOf(jadwal.getTanggal()));
                statement.setTime(5,
                        java.sql.Time.valueOf(jadwal.getJamTayang()));

                statement.executeUpdate();

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data jadwal!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
