package cinematicket.model;

public class Pelanggan extends Pengguna {
    private String email;
    private String nomorTelepon;

    public Pelanggan(String idPengguna, String nama, String username, String password,
                     String email, String nomorTelepon) {
        super(idPengguna, nama, username, password);
        this.email = email;
        this.nomorTelepon = nomorTelepon;
    }

    public void lihatFilm() { System.out.println("Menampilkan daftar film."); }
    public void lihatJadwal() { System.out.println("Menampilkan jadwal film."); }
    public void pesanTiket() { System.out.println("Pelanggan memulai pemesanan."); }
    public void lihatRiwayat() { System.out.println("Menampilkan riwayat pemesanan."); }

    @Override
    public void tampilkanInformasi() {
        System.out.println("Pelanggan: " + getNama() + " | Email: " + email
                + " | Telepon: " + nomorTelepon);
    }

    public String getEmail() { return email; }
    public String getNomorTelepon() { return nomorTelepon; }
    public void setEmail(String email) { this.email = email; }
    public void setNomorTelepon(String nomorTelepon) { this.nomorTelepon = nomorTelepon; }
}
