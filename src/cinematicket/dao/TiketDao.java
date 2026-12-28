package cinematicket.dao;

import cinematicket.KoneksiDatabase;
import cinematicket.model.DetailPemesanan;
import cinematicket.model.Pemesanan;
import cinematicket.model.Tiket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TiketDao {

    public boolean simpanSemua(Pemesanan pemesanan) {

        String sql = "INSERT INTO tiket "
                + "(id_tiket, id_pemesanan, id_detail, status_tiket) "
                + "SELECT ?, ?, d.id_detail, 'AKTIF' "
                + "FROM detail_pemesanan d "
                + "JOIN kursi k ON d.id_kursi = k.id_kursi "
                + "WHERE d.id_pemesanan = ? "
                + "AND d.id_jadwal = ? "
                + "AND k.id_studio = ? "
                + "AND k.nomor_kursi = ?";

        try (Connection koneksi = KoneksiDatabase.getConnection()) {

            if (koneksi == null) {
                return false;
            }

            koneksi.setAutoCommit(false);

            try (PreparedStatement statement =
                    koneksi.prepareStatement(sql)) {

                for (Tiket tiket : pemesanan.getDaftarTiket()) {

                    statement.setString(1, tiket.getKodeTiket());
                    statement.setString(2, pemesanan.getIdPemesanan());
                    statement.setString(3, pemesanan.getIdPemesanan());
                    statement.setString(4,
                            pemesanan.getJadwal().getIdJadwal());
                    statement.setString(5,
                            pemesanan.getJadwal().getStudio().getIdStudio());
                    statement.setString(6, tiket.getNomorKursi());

                    int hasil = statement.executeUpdate();

                    if (hasil != 1) {
                        throw new SQLException(
                                "Gagal menemukan detail kursi untuk tiket: "
                                + tiket.getKodeTiket());
                    }
                }

                koneksi.commit();
                return true;

            } catch (SQLException e) {

                koneksi.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data tiket!");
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

                // Mengubah status seluruh detail kursi.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlDetail)) {

                    statement.setString(
                            1, pemesanan.getIdPemesanan());

                    statement.executeUpdate();
                }

                // Mengubah status pemesanan.
                try (PreparedStatement statement =
                        koneksi.prepareStatement(sqlPemesanan)) {

                    statement.setString(
                            1, pemesanan.getIdPemesanan());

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
