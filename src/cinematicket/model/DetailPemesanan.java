package cinematicket.model;

public class DetailPemesanan {
    private final String idDetail;
    private final Kursi kursi;
    private final double harga;

    public DetailPemesanan(String idDetail, Kursi kursi, double harga) {
        if (harga < 0) throw new IllegalArgumentException("Harga tidak boleh negatif.");
        this.idDetail = idDetail;
        this.kursi = kursi;
        this.harga = harga;
    }

    public double hitungSubtotal() { return harga; }
    public void tampilkanDetail() {
        System.out.println("Kursi " + kursi.getNomorKursi() + " - Rp" + harga);
    }
    public String getIdDetail() { return idDetail; }
    public Kursi getKursi() { return kursi; }
    public double getHarga() { return harga; }
}
