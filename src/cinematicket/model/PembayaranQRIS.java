package cinematicket.model;

import cinematicket.interfaces.MetodePembayaran;

public class PembayaranQRIS implements MetodePembayaran {

    private boolean sudahDibayar;
    private final boolean simulasiBerhasil;

    // Menentukan hasil simulasi pembayaran QRIS.
    public PembayaranQRIS(boolean simulasiBerhasil) {
        this.simulasiBerhasil = simulasiBerhasil;
    }

    @Override
    public boolean bayar(double total, double uangDibayar) {

        if (total > 0 && simulasiBerhasil) {

            sudahDibayar = true;

            System.out.println("\nPembayaran QRIS berhasil!");
            System.out.printf("Total pembayaran: Rp%.0f%n", total);
            System.out.println("Status: Berhasil (simulasi QRIS).");

        } else {

            sudahDibayar = false;

            System.out.println("\nPembayaran QRIS gagal!");
            System.out.printf("Total pembayaran: Rp%.0f%n", total);
            System.out.println("Status: Gagal (simulasi QRIS).");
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
