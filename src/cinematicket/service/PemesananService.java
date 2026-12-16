package cinematicket.service;

import cinematicket.model.*;
import java.util.ArrayList;
import java.util.List;

public class PemesananService {
    public Pemesanan buatPemesanan(String idPemesanan, Pelanggan pelanggan,
                                   Jadwal jadwal, String nomorKursi) {
        return buatPemesanan(idPemesanan, pelanggan, jadwal, List.of(nomorKursi));
    }

    public Pemesanan buatPemesanan(String idPemesanan, Pelanggan pelanggan,
                                   Jadwal jadwal, List<String> nomorKursi) {
        if (nomorKursi == null || nomorKursi.isEmpty()) {
            throw new IllegalArgumentException("Pilih minimal satu kursi.");
        }

        // Validasi seluruh kursi lebih dahulu agar tidak terjadi pemesanan setengah jalan.
        for (String nomor : nomorKursi) {
            if (!jadwal.cekKetersediaanKursi(nomor)) {
                throw new IllegalStateException("Kursi " + nomor + " tidak tersedia.");
            }
        }

        Pemesanan pemesanan = new Pemesanan(idPemesanan, pelanggan, jadwal);
        List<String> berhasilDipesan = new ArrayList<>();
        try {
            int nomorDetail = 1;
            for (String nomor : nomorKursi) {
                if (!jadwal.pesanKursi(nomor)) {
                    throw new IllegalStateException("Kursi " + nomor + " baru saja dipesan.");
                }
                berhasilDipesan.add(nomor.toUpperCase());
                Kursi kursi = jadwal.getStudio().cariKursi(nomor);
                pemesanan.tambahDetail(new DetailPemesanan(
                        idPemesanan + "-D" + nomorDetail++, kursi,
                        jadwal.getFilm().getHargaTiket()));
            }
        } catch (RuntimeException e) {
            berhasilDipesan.forEach(jadwal::batalkanKursi);
            throw e;
        }
        return pemesanan;
    }
}
