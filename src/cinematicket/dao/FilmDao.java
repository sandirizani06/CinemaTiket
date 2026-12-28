package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FilmDao {

    public boolean simpan(Film film) {

        String sql = "INSERT INTO film "
                + "(id_film, judul, genre, durasi, batas_usia, harga) "
                + "VALUES (?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "judul = VALUES(judul), "
                + "genre = VALUES(genre), "
                + "durasi = VALUES(durasi), "
                + "batas_usia = VALUES(batas_usia), "
                + "harga = VALUES(harga)";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                statement.setString(1, film.getIdFilm());
                statement.setString(2, film.getJudul());
                statement.setString(3, film.getGenre().name());
                statement.setInt(4, film.getDurasiMenit());
                statement.setInt(5, film.getBatasUsia());
                statement.setDouble(6, film.getHargaTiket());

                statement.executeUpdate();

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data film!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
