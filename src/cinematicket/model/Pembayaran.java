
package cinematicket.model;

import cinematicket.interfaces.MetodePembayaran;
import cinematicket.enums.StatusPembayaran;
import java.time.LocalDateTime;

public class Pembayaran {

    private final String idPembayaran;
    private final double totalPembayaran;
    private StatusPembayaran statusPembayaran;
    private final MetodePembayaran metodePembayaran;
    private final LocalDateTime tanggalPembayaran;

    private double uangDibayar;
    private double kembalian;

    public Pembayaran(String idPembayaran, double totalPembayaran,
                      MetodePembayaran metodePembayaran) {

        this.idPembayaran = idPembayaran;
        this.totalPembayaran = totalPembayaran;
        this.metodePembayaran = metodePembayaran;
        this.statusPembayaran = StatusPembayaran.MENUNGGU;
        this.tanggalPembayaran = LocalDateTime.now();
    }

    public boolean prosesPembayaran(double uangDibayar) {

        boolean berhasil = metodePembayaran.bayar(
                totalPembayaran,
                uangDibayar
        );

        if (berhasil && metodePembayaran.validasiPembayaran()) {
            statusPembayaran = StatusPembayaran.BERHASIL;
        } else {
            statusPembayaran = StatusPembayaran.GAGAL;
        }

        if (metodePembayaran instanceof PembayaranTunai) {
            PembayaranTunai tunai = (PembayaranTunai) metodePembayaran;
            this.uangDibayar = tunai.getUangDibayar();
            this.kembalian = tunai.getKembalian();
        }

        return statusPembayaran == StatusPembayaran.BERHASIL;
    }

    public void tampilkanBuktiPembayaran() {

        System.out.println("\n========== BUKTI PEMBAYARAN ==========");
        System.out.println("ID Pembayaran : " + idPembayaran);
        System.out.println("Metode        : " + metodePembayaran.getNamaMetode());
        System.out.printf("Total         : Rp%.0f%n", totalPembayaran);

        if (metodePembayaran instanceof PembayaranTunai) {
            System.out.printf("Uang Dibayar  : Rp%.0f%n", uangDibayar);
            System.out.printf("Kembalian     : Rp%.0f%n", kembalian);
        }

        System.out.println("Status        : " + statusPembayaran);
        System.out.println("Tanggal       : " + tanggalPembayaran);
        System.out.println("======================================");
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public double getTotalPembayaran() {
        return totalPembayaran;
    }

    public StatusPembayaran getStatusPembayaran() {
        return statusPembayaran;
    }

    public MetodePembayaran getMetodePembayaran() {
        return metodePembayaran;
    }

    public LocalDateTime getTanggalPembayaran() {
        return tanggalPembayaran;
    }

    public double getUangDibayar() {
        return uangDibayar;
    }

    public double getKembalian() {
        return kembalian;
    }
}
