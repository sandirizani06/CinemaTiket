package cinematicket.service;

import cinematicket.model.Bioskop;
import cinematicket.model.Jadwal;

public class JadwalService {
    private final Bioskop bioskop;

    public JadwalService(Bioskop bioskop) { this.bioskop = bioskop; }

    public void tambahJadwal(Jadwal jadwal) { bioskop.tambahJadwal(jadwal); }

    public Jadwal cariJadwal(String idJadwal) {
        return bioskop.getDaftarJadwal().stream()
                .filter(j -> j.getIdJadwal().equals(idJadwal))
                .findFirst().orElse(null);
    }
}
