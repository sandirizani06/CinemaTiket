
package cinematicket.interfaces;

public interface MetodePembayaran {

    // Memproses pembayaran berdasarkan total dan uang yang dibayarkan
    boolean bayar(double total, double uangDibayar);

    // Memeriksa apakah pembayaran berhasil
    boolean validasiPembayaran();

    // Mengambil nama metode pembayaran
    String getNamaMetode();
}

