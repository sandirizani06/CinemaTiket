
package cinematicket.service;

import cinematicket.model.*;
import cinematicket.interfaces.MetodePembayaran;

public class PembayaranService {

    public Pembayaran proses(String idPembayaran,
                             Pemesanan pemesanan,
                             MetodePembayaran metodePembayaran,
                             double uangDibayar) {

        if (pemesanan.getStatusPemesanan().name().equals("DIBATALKAN")) {
            throw new IllegalStateException("Pemesanan sudah dibatalkan.");
        }

        Pembayaran pembayaran = new Pembayaran(
                idPembayaran,
                pemesanan.hitungTotal(),
                metodePembayaran
        );

        pemesanan.setPembayaran(pembayaran);

        if (pembayaran.prosesPembayaran(uangDibayar)) {

            // Konfirmasi pemesanan jika pembayaran berhasil
            pemesanan.konfirmasiPemesanan();

            // Membuat tiket berdasarkan jumlah kursi yang dipesan
            int nomor = 1;

            for (DetailPemesanan detail : pemesanan.getDetailPemesanan()) {

                pemesanan.tambahTiket(new Tiket(
                        pemesanan.getIdPemesanan() + "-T" + nomor++,
                        pemesanan,
                        detail.getKursi().getNomorKursi()
                ));
            }
        }

        return pembayaran;
    }
}
