package cinematicket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Studio {
    private final String idStudio;
    private String namaStudio;
    private final List<Kursi> daftarKursi = new ArrayList<>();

    public Studio(String idStudio, String namaStudio) {
        this.idStudio = idStudio;
        this.namaStudio = namaStudio;
    }

    public void tambahKursi(Kursi kursi) {
        boolean sudahAda = daftarKursi.stream()
                .anyMatch(k -> k.getNomorKursi().equalsIgnoreCase(kursi.getNomorKursi()));
        if (sudahAda) throw new IllegalArgumentException("Nomor kursi sudah ada.");
        daftarKursi.add(kursi);
    }

    public void tampilkanKursi() {
        for (Kursi kursi : daftarKursi) System.out.println(kursi);
    }

    public Kursi cariKursi(String nomor) {
        return daftarKursi.stream()
                .filter(k -> k.getNomorKursi().equalsIgnoreCase(nomor))
                .findFirst().orElse(null);
    }

    public String getIdStudio() { return idStudio; }
    public String getNamaStudio() { return namaStudio; }
    public void setNamaStudio(String namaStudio) { this.namaStudio = namaStudio; }
    public List<Kursi> getDaftarKursi() { return Collections.unmodifiableList(daftarKursi); }
}
