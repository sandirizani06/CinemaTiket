package cinematicket.model;

import cinematicket.enums.StatusKursi;

public class Kursi {
    private final String nomorKursi;
    private StatusKursi statusKursi;

    public Kursi(String nomorKursi) {
        this.nomorKursi = nomorKursi;
        this.statusKursi = StatusKursi.TERSEDIA;
    }

    public boolean tersedia() {
        return statusKursi == StatusKursi.TERSEDIA;
    }

    public void nonaktifkan() { statusKursi = StatusKursi.TIDAK_AKTIF; }
    public void aktifkan() { statusKursi = StatusKursi.TERSEDIA; }
    public String getNomorKursi() { return nomorKursi; }
    public StatusKursi getStatusKursi() { return statusKursi; }

    @Override
    public String toString() {
        return nomorKursi + " (" + statusKursi + ")";
    }
}
