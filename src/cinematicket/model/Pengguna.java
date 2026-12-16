package cinematicket.model;

public abstract class Pengguna {
    private final String idPengguna;
    private String nama;
    private final String username;
    private String password;

    public Pengguna(String idPengguna, String nama, String username, String password) {
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        System.out.println("Berhasil logout.");
    }

    public abstract void tampilkanInformasi();

    public String getIdPengguna() { return idPengguna; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }

    // Untuk latihan sederhana. Aplikasi nyata tidak boleh menyimpan password polos.
    public void setNama(String nama) { this.nama = nama; }
    public void setPassword(String password) { this.password = password; }
}
