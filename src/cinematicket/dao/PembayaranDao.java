package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Pembayaran;
import cinematicket.model.Pemesanan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PembayaranDao {

    public boolean simpan(Pembayaran pembayaran, Pemesanan pemesanan) {

        String sqlPembayaran = "INSERT INTO pembayaran "
                + "(id_pembayaran, id_pemesanan, metode_pembayaran, "
                + "total_pembayaran, uang_dibayar, kembalian, "
                + "status_pembayaran, tanggal_pembayaran) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        String sqlPemesanan = "UPDATE pemesanan "
                + "SET status_pemesanan = ? "
                + "WHERE id_pemesanan = ?";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            koneksi.setAutoCommit(false);

            try {

                // Menyimpan data pembayaran.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlPembayaran)) {

                    statement.setString(
                            1, pembayaran.getIdPembayaran());

                    statement.setString(
                            2, pemesanan.getIdPemesanan());

                    statement.setString(
                            3, pembayaran.getMetodePembayaran()
                                    .getNamaMetode());

                    statement.setDouble(
                            4, pembayaran.getTotalPembayaran());

                    statement.setDouble(
                            5, pembayaran.getUangDibayar());

                    statement.setDouble(
                            6, pembayaran.getKembalian());

                    statement.setString(
                            7, pembayaran.getStatusPembayaran().name());

                    statement.setTimestamp(
                            8, java.sql.Timestamp.valueOf(
                                    pembayaran.getTanggalPembayaran()));

                    statement.executeUpdate();
                }

                // Memperbarui status pemesanan.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlPemesanan)) {

                    statement.setString(
                            1, pemesanan.getStatusPemesanan().name());

                    statement.setString(
                            2, pemesanan.getIdPemesanan());

                    int hasil = statement.executeUpdate();

                    if (hasil == 0) {
                        throw new SQLException(
                                "Data pemesanan tidak ditemukan.");
                    }
                }

                koneksi.commit();
                return true;

            } catch (SQLException e) {

                koneksi.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data pembayaran!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }
}
