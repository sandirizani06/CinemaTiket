package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.Pemesanan;
import cinematicket.model.DetailPemesanan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PemesananDao {

    public boolean simpan(Pemesanan pemesanan) {

        String sqlPemesanan = "INSERT INTO pemesanan "
                + "(id_pemesanan, id_pelanggan, id_jadwal, "
                + "tanggal_pemesanan, total_pembayaran, status_pemesanan) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlDetail = "INSERT INTO detail_pemesanan "
                + "(id_pemesanan, id_jadwal, id_kursi, harga, status_detail) "
                + "SELECT ?, ?, id_kursi, ?, 'AKTIF' "
                + "FROM kursi "
                + "WHERE id_studio = ? AND nomor_kursi = ?";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            koneksi.setAutoCommit(false);

            try {

                // Menyimpan data utama pemesanan.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlPemesanan)) {

                    statement.setString(
                            1, pemesanan.getIdPemesanan());

                    statement.setString(
                            2, pemesanan.getPelanggan().getIdPengguna());

                    statement.setString(
                            3, pemesanan.getJadwal().getIdJadwal());

                    statement.setTimestamp(
                            4, java.sql.Timestamp.valueOf(
                                    pemesanan.getTanggalPemesanan()));

                    statement.setDouble(
                            5, pemesanan.hitungTotal());

                    statement.setString(
                            6, pemesanan.getStatusPemesanan().name());

                    statement.executeUpdate();
                }

                // Menyimpan detail kursi dengan status AKTIF.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlDetail)) {

                    for (DetailPemesanan detail :
                            pemesanan.getDetailPemesanan()) {

                        statement.setString(
                                1, pemesanan.getIdPemesanan());

                        statement.setString(
                                2, pemesanan.getJadwal().getIdJadwal());

                        statement.setDouble(
                                3, detail.getHarga());

                        statement.setString(
                                4, pemesanan.getJadwal()
                                        .getStudio().getIdStudio());

                        statement.setString(
                                5, detail.getKursi().getNomorKursi());

                        int hasil = statement.executeUpdate();

                        if (hasil == 0) {
                            throw new SQLException(
                                    "Kursi tidak ditemukan: "
                                    + detail.getKursi().getNomorKursi());
                        }
                    }
                }

                koneksi.commit();
                return true;

            } catch (SQLException e) {

                koneksi.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data pemesanan!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }

    // Membatalkan pemesanan dan melepaskan kursi.
    public boolean batalkan(Pemesanan pemesanan) {

        String sqlDetail = "UPDATE detail_pemesanan "
                + "SET status_detail = 'DIBATALKAN' "
                + "WHERE id_pemesanan = ? "
                + "AND status_detail = 'AKTIF'";

        String sqlPemesanan = "UPDATE pemesanan "
                + "SET status_pemesanan = 'DIBATALKAN' "
                + "WHERE id_pemesanan = ? "
                + "AND status_pemesanan = 'MENUNGGU_PEMBAYARAN'";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            koneksi.setAutoCommit(false);

            try {

                // Mengubah status detail kursi.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlDetail)) {

                    statement.setString(1, pemesanan.getIdPemesanan());
                    statement.executeUpdate();
                }

                // Mengubah status pemesanan.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlPemesanan)) {

                    statement.setString(1, pemesanan.getIdPemesanan());

                    int hasil = statement.executeUpdate();

                    if (hasil == 0) {
                        throw new SQLException(
                                "Pemesanan tidak ditemukan atau "
                                + "sudah tidak menunggu pembayaran.");
                    }
                }

                koneksi.commit();

                // Memperbarui status objek Java.
                pemesanan.batalkanPemesanan();

                // Melepaskan kursi dari memori Java.
                for (DetailPemesanan detail :
                        pemesanan.getDetailPemesanan()) {

                    pemesanan.getJadwal().batalkanKursi(
                            detail.getKursi().getNomorKursi());
                }

                return true;

            } catch (SQLException e) {
                koneksi.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Gagal membatalkan pemesanan!");
            System.out.println("Pesan error: " + e.getMessage());

            return false;
        }
    }

}
