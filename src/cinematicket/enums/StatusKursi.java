package cinematicket.enums;

/**
 * Status ini menunjukkan apakah kursi pada denah studio dapat digunakan.
 * Status pemesanan kursi diperiksa pada objek Jadwal, bukan disimpan global di Kursi.
 */
public enum StatusKursi {
    TERSEDIA, TIDAK_AKTIF
}
