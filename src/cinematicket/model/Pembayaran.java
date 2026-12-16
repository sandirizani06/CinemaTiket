package cinematicket.model;

import cinematicket.enums.StatusPembayaran;
import cinematicket.interfaces.MetodePembayaran;
import java.time.LocalDateTime;

public class Pembayaran {
    private final String idPembayaran;
    private final double totalPembayaran;
    private StatusPembayaran statusPembayaran;
    private final MetodePembayaran metodePembayaran;
    private final LocalDateTime tanggalPembayaran;

    public Pembayaran(String idPembayaran, double totalPembayaran,
                      MetodePembayaran metodePembayaran) {
        this.idPembayaran = idPembayaran;
        this.totalPembayaran = totalPembayaran;
        this.metodePembayaran = metodePembayaran;
        this.statusPembayaran = StatusPembayaran.MENUNGGU;
        this.tanggalPembayaran = LocalDateTime.now();
    }

    public boolean prosesPembayaran() {
        boolean berhasil = metodePembayaran.bayar(totalPembayaran)
                && metodePembayaran.validasiPembayaran();
        statusPembayaran = berhasil ? StatusPembayaran.BERHASIL : StatusPembayaran.GAGAL;
        return berhasil;
    }

    public void tampilkanBuktiPembayaran() {
        System.out.println("Pembayaran " + idPembayaran + " | "
                + metodePembayaran.getNamaMetode() + " | Rp" + totalPembayaran
                + " | " + statusPembayaran);
    }

    public String getIdPembayaran() { return idPembayaran; }
    public double getTotalPembayaran() { return totalPembayaran; }
    public StatusPembayaran getStatusPembayaran() { return statusPembayaran; }
    public MetodePembayaran getMetodePembayaran() { return metodePembayaran; }
    public LocalDateTime getTanggalPembayaran() { return tanggalPembayaran; }
}
