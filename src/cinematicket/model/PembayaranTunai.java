
package cinematicket.model;

import cinematicket.interfaces.MetodePembayaran;

public class PembayaranTunai implements MetodePembayaran {

    private boolean sudahDibayar;
    private double uangDibayar;
    private double kembalian;

    @Override
    public boolean bayar(double total, double uangDibayar) {

        this.uangDibayar = uangDibayar;

        // Memeriksa apakah uang yang diberikan cukup
        if (uangDibayar >= total && total > 0) {

            kembalian = uangDibayar - total;
            sudahDibayar = true;

            System.out.println("\nPembayaran tunai berhasil!");
            System.out.printf("Total pembayaran : Rp%.0f%n", total);
            System.out.printf("Uang diterima    : Rp%.0f%n", uangDibayar);
            System.out.printf("Uang kembalian   : Rp%.0f%n", kembalian);

        } else {

            kembalian = 0;
            sudahDibayar = false;

            System.out.println("\nPembayaran tunai gagal!");
            System.out.printf("Total pembayaran : Rp%.0f%n", total);
            System.out.printf("Uang diberikan   : Rp%.0f%n", uangDibayar);
            System.out.println("Uang pembayaran tidak mencukupi.");
        }

        return sudahDibayar;
    }

    @Override
    public boolean validasiPembayaran() {
        return sudahDibayar;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }

    public double getUangDibayar() {
        return uangDibayar;
    }

    public double getKembalian() {
        return kembalian;
    }
}
