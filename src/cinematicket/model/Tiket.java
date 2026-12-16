package cinematicket.model;

import java.time.LocalDateTime;

public class Tiket {
    private final String kodeTiket;
    private final Pemesanan pemesanan;
    private final String nomorKursi;
    private final LocalDateTime tanggalTerbit;

    public Tiket(String kodeTiket, Pemesanan pemesanan, String nomorKursi) {
        this.kodeTiket = kodeTiket;
        this.pemesanan = pemesanan;
        this.nomorKursi = nomorKursi;
        this.tanggalTerbit = LocalDateTime.now();
    }

    public void cetakTiket() { tampilkanTiket(); }

    public void tampilkanTiket() {
        System.out.println("Kode tiket : " + kodeTiket);
        System.out.println("Film       : " + pemesanan.getJadwal().getFilm().getJudul());
        System.out.println("Jadwal     : " + pemesanan.getJadwal().getTanggal()
                + " " + pemesanan.getJadwal().getJamTayang());
        System.out.println("Kursi      : " + nomorKursi);
        System.out.println("Pemesan    : " + pemesanan.getPelanggan().getNama());
    }

    public String getKodeTiket() { return kodeTiket; }
    public Pemesanan getPemesanan() { return pemesanan; }
    public String getNomorKursi() { return nomorKursi; }
    public LocalDateTime getTanggalTerbit() { return tanggalTerbit; }
}
