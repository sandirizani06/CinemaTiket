package cinematicket.model;

import cinematicket.enums.StatusPemesanan;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pemesanan {
    private final String idPemesanan;
    private final Pelanggan pelanggan;
    private final Jadwal jadwal;
    private final List<DetailPemesanan> detailPemesanan = new ArrayList<>();
    private final LocalDateTime tanggalPemesanan;
    private StatusPemesanan statusPemesanan = StatusPemesanan.MENUNGGU_PEMBAYARAN;
    private final List<Tiket> daftarTiket = new ArrayList<>();
    private Pembayaran pembayaran;

    public Pemesanan(String idPemesanan, Pelanggan pelanggan, Jadwal jadwal) {
        this.idPemesanan = idPemesanan;
        this.pelanggan = pelanggan;
        this.jadwal = jadwal;
        this.tanggalPemesanan = LocalDateTime.now();
    }

    public void tambahDetail(DetailPemesanan detail) { detailPemesanan.add(detail); }

    // Contoh method overloading: satu kursi atau beberapa kursi.
    public void buatPemesanan(DetailPemesanan detail) { tambahDetail(detail); }
    public void buatPemesanan(List<DetailPemesanan> beberapaDetail) {
        detailPemesanan.addAll(beberapaDetail);
    }

    public double hitungTotal() {
        return detailPemesanan.stream().mapToDouble(DetailPemesanan::hitungSubtotal).sum();
    }

    public void konfirmasiPemesanan() { statusPemesanan = StatusPemesanan.BERHASIL; }
    public void batalkanPemesanan() { statusPemesanan = StatusPemesanan.DIBATALKAN; }
    public void tambahTiket(Tiket tiket) { daftarTiket.add(tiket); }
    public void setPembayaran(Pembayaran pembayaran) { this.pembayaran = pembayaran; }

    public String getIdPemesanan() { return idPemesanan; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Jadwal getJadwal() { return jadwal; }
    public List<DetailPemesanan> getDetailPemesanan() { return Collections.unmodifiableList(detailPemesanan); }
    public LocalDateTime getTanggalPemesanan() { return tanggalPemesanan; }
    public StatusPemesanan getStatusPemesanan() { return statusPemesanan; }
    public List<Tiket> getDaftarTiket() { return Collections.unmodifiableList(daftarTiket); }
    public Pembayaran getPembayaran() { return pembayaran; }
}
