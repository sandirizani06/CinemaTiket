package cinematicket.model;

import cinematicket.interfaces.MetodePembayaran;

public class PembayaranTunai implements MetodePembayaran {
    private boolean sudahDibayar;

    @Override
    public boolean bayar(double jumlah) {
        sudahDibayar = jumlah >= 0;
        System.out.println("Simulasi pembayaran tunai: Rp" + jumlah);
        return sudahDibayar;
    }

    @Override
    public boolean validasiPembayaran() { return sudahDibayar; }

    @Override
    public String getNamaMetode() { return "Tunai"; }
}
