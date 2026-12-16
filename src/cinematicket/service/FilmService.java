package cinematicket.service;

import cinematicket.model.Bioskop;
import cinematicket.model.Film;

public class FilmService {
    private final Bioskop bioskop;

    public FilmService(Bioskop bioskop) { this.bioskop = bioskop; }

    public void tambahFilm(Film film) { bioskop.tambahFilm(film); }

    public boolean cariFilm(String idFilm) {
        return bioskop.getDaftarFilm().stream()
                .anyMatch(f -> f.getIdFilm().equals(idFilm));
    }
}
