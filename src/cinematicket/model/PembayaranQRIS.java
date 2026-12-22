
package cinematicket.model;

import cinematicket.interfaces.MetodePembayaran;

public class PembayaranQRIS implements MetodePembayaran {

    private boolean sudahDibayar;

    @Override
    public boolean bayar(double total, double uangDibayar) {

        // Simulasi pembayaran QRIS
        if (total > 0) {

            sudahDibayar = true;

            System.out.println("\nPembayaran QRIS berhasil!");
            System.out.printf("Total pembayaran: Rp%.0f%n", total);
            System.out.println("Status: Pembayaran berhasil (simulasi).");

        } else {

            sudahDibayar = false;

            System.out.println("\nPembayaran QRIS gagal!");
            System.out.println("Total pembayaran tidak valid.");
        }

        return sudahDibayar;
    }

    @Override
    public boolean validasiPembayaran() {
        return sudahDibayar;
    }

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }
}
