package cinematicket.model;

import cinematicket.enums.GenreFilm;

public class Film {
    private final String idFilm;
    private String judul;
    private GenreFilm genre;
    private int durasiMenit;
    private int batasUsia;
    private double hargaTiket;

    public Film(String idFilm, String judul, GenreFilm genre,
                int durasiMenit, int batasUsia, double hargaTiket) {
        if (durasiMenit <= 0 || hargaTiket < 0 || batasUsia < 0) {
            throw new IllegalArgumentException("Durasi, batas usia, atau harga tidak valid.");
        }
        this.idFilm = idFilm;
        this.judul = judul;
        this.genre = genre;
        this.durasiMenit = durasiMenit;
        this.batasUsia = batasUsia;
        this.hargaTiket = hargaTiket;
    }

    public void tampilkanFilm() {
        System.out.println(judul + " | " + genre + " | " + durasiMenit
                + " menit | Rp" + hargaTiket);
    }

    public void ubahInformasi(String judul, GenreFilm genre,
                              int durasiMenit, int batasUsia, double hargaTiket) {
        if (durasiMenit <= 0 || hargaTiket < 0 || batasUsia < 0) {
            throw new IllegalArgumentException("Data film tidak valid.");
        }
        this.judul = judul;
        this.genre = genre;
        this.durasiMenit = durasiMenit;
        this.batasUsia = batasUsia;
        this.hargaTiket = hargaTiket;
    }

    public String getIdFilm() { return idFilm; }
    public String getJudul() { return judul; }
    public GenreFilm getGenre() { return genre; }
    public int getDurasiMenit() { return durasiMenit; }
    public int getBatasUsia() { return batasUsia; }
    public double getHargaTiket() { return hargaTiket; }
    public void setJudul(String judul) { this.judul = judul; }
}
