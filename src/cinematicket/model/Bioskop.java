package cinematicket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bioskop {
    private final String namaBioskop;
    private final List<Film> daftarFilm = new ArrayList<>();
    private final List<Studio> daftarStudio = new ArrayList<>();
    private final List<Jadwal> daftarJadwal = new ArrayList<>();

    public Bioskop(String namaBioskop) { 
        this.namaBioskop = namaBioskop; 
    }

    public void tambahFilm(Film film) { 
        daftarFilm.add(film); 
    }
    public void tambahStudio(Studio studio) { 
        daftarStudio.add(studio); 
    }
    public void tambahJadwal(Jadwal jadwal) { 
        daftarJadwal.add(jadwal); 
    }

    public void tampilkanFilm() {
        for (Film film : daftarFilm) film.tampilkanFilm();
    }

    public void tampilkanJadwal() {
        for (Jadwal jadwal : daftarJadwal) jadwal.tampilkanJadwal();
    }

    public void kelolaData() {
        System.out.println("Pengelolaan data " + namaBioskop);
    }

    public String getNamaBioskop() { return namaBioskop; }
    public List<Film> getDaftarFilm() { return Collections.unmodifiableList(daftarFilm); }
    public List<Studio> getDaftarStudio() { return Collections.unmodifiableList(daftarStudio); }
    public List<Jadwal> getDaftarJadwal() { return Collections.unmodifiableList(daftarJadwal); }
}
