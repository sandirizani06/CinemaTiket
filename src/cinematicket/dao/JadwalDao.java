package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Jadwal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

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
        // Memuat kursi yang sudah dipesan dari database.
    public boolean muatKursiTerpesan(Jadwal jadwal) {

        String sql = "SELECT k.nomor_kursi "
                + "FROM detail_pemesanan d "
                + "JOIN kursi k ON d.id_kursi = k.id_kursi "
                + "WHERE d.id_jadwal = ? "
                + "AND d.status_detail = 'AKTIF'";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                statement.setString(1, jadwal.getIdJadwal());

                try (ResultSet hasil = statement.executeQuery()) {

                    while (hasil.next()) {

                        String nomorKursi =
                                hasil.getString("nomor_kursi");

                        // Menandai kursi sebagai sudah dipesan
                        // pada objek jadwal di memori Java.
                        boolean berhasil = jadwal.pesanKursi(nomorKursi);

                        if (!berhasil) {
                            System.out.println(
                                    "Gagal memuat kursi: " + nomorKursi);
                            return false;
                        }
                    }
                }

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Gagal memuat kursi terpesan!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
