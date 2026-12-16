package cinematicket.model;

public class Admin extends Pengguna {
    public Admin(String idPengguna, String nama, String username, String password) {
        super(idPengguna, nama, username, password);
    }

    public void tambahFilm(Film film) {
        System.out.println("Permintaan tambah film: " + film.getJudul());
    }

    public void ubahFilm(Film film) {
        System.out.println("Permintaan ubah film: " + film.getJudul());
    }

    public void hapusFilm(String judulFilm) {
        System.out.println("Permintaan hapus film: " + judulFilm);
    }

    public void kelolaJadwal() {
        System.out.println("Admin mengelola jadwal.");
    }

    public void lihatTransaksi() {
        System.out.println("Admin melihat transaksi.");
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Admin: " + getNama() + " (ID: " + getIdPengguna() + ")");
    }
}
