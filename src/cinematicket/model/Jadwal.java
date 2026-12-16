package cinematicket.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Jadwal {
    private final String idJadwal;
    private LocalDate tanggal;
    private LocalTime jamTayang;
    private Film film;
    private Studio studio;
    // Kursi dipesan disimpan per jadwal, bukan pada objek Kursi secara global.
    private final Set<String> kursiDipesan = new HashSet<>();

    public Jadwal(String idJadwal, LocalDate tanggal, LocalTime jamTayang,
                  Film film, Studio studio) {
        this.idJadwal = idJadwal;
        this.tanggal = tanggal;
        this.jamTayang = jamTayang;
        this.film = film;
        this.studio = studio;
    }

    public boolean cekKetersediaanKursi(String nomorKursi) {
        Kursi kursi = studio.cariKursi(nomorKursi);
        return kursi != null && kursi.tersedia()
                && !kursiDipesan.contains(nomorKursi.toUpperCase());
    }

    public boolean pesanKursi(String nomorKursi) {
        if (!cekKetersediaanKursi(nomorKursi)) return false;
        kursiDipesan.add(nomorKursi.toUpperCase());
        return true;
    }

    public void batalkanKursi(String nomorKursi) {
        kursiDipesan.remove(nomorKursi.toUpperCase());
    }

    public String getIdJadwal() { return idJadwal; }
    public LocalDate getTanggal() { return tanggal; }
    public LocalTime getJamTayang() { return jamTayang; }
    public Film getFilm() { return film; }
    public Studio getStudio() { return studio; }
    public Set<String> getKursiDipesan() { return Collections.unmodifiableSet(kursiDipesan); }

    public void tampilkanJadwal() {
        System.out.println(film.getJudul() + " | " + tanggal + " " + jamTayang
                + " | " + studio.getNamaStudio());
    }
}
