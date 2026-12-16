package cinematicket.interfaces;

public interface MetodePembayaran {
    boolean bayar(double jumlah);
    boolean validasiPembayaran();
    String getNamaMetode();
}
