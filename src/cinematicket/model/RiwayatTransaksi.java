package cinematicket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RiwayatTransaksi {
    private final List<Pemesanan> daftarPemesanan = new ArrayList<>();

    public void tambahTransaksi(Pemesanan pemesanan) {
        daftarPemesanan.add(pemesanan);
    }

    public void tampilkanRiwayat() {
        for (Pemesanan p : daftarPemesanan) {
            System.out.println(p.getIdPemesanan() + " | "
                    + p.getPelanggan().getNama() + " | Rp" + p.hitungTotal()
                    + " | " + p.getStatusPemesanan());
        }
    }

    public Pemesanan cariTransaksi(String idPemesanan) {
        return daftarPemesanan.stream()
                .filter(p -> p.getIdPemesanan().equals(idPemesanan))
                .findFirst().orElse(null);
    }

    public List<Pemesanan> getDaftarPemesanan() {
        return Collections.unmodifiableList(daftarPemesanan);
    }
}
