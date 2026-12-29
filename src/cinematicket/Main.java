
package cinematicket;

import cinematicket.enums.GenreFilm;
import cinematicket.interfaces.MetodePembayaran;
import cinematicket.model.*;
import cinematicket.service.PemesananService;
import cinematicket.service.PembayaranService;
import cinematicket.dao.PelangganDao;
import cinematicket.dao.FilmDao;
import cinematicket.dao.StudioDao;
import cinematicket.dao.KursiDao;
import cinematicket.dao.JadwalDao;
import cinematicket.dao.PemesananDao;
import cinematicket.dao.PembayaranDao;
import cinematicket.dao.TiketDao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        java.sql.Connection koneksi = KoneksiDatabase.getConnection();

if (koneksi != null) {
    System.out.println("Berhasil terhubung ke database cinema_ticket!");

    try {
        koneksi.close();
    } catch (java.sql.SQLException e) {
        System.out.println("Gagal menutup koneksi: " + e.getMessage());
    }

} else {
    System.out.println("Database belum dapat diakses.");
}

Bioskop bioskop = buatDataAwal();

// Menyimpan seluruh data film ke database.
FilmDao filmDao = new FilmDao();

    for (Film film : bioskop.getDaftarFilm()) {

    boolean filmTersimpan = filmDao.simpan(film);

    if (filmTersimpan) {
        System.out.println("Film berhasil disimpan: "
                + film.getJudul());
    } else {
        System.out.println("Gagal menyimpan film: "
                + film.getJudul());

        return;
    }
}

// Menyimpan data studio ke database.
StudioDao studioDao = new StudioDao();

for (Studio studio : bioskop.getDaftarStudio()) {

    boolean studioTersimpan = studioDao.simpan(studio);

    if (studioTersimpan) {
        System.out.println("Studio berhasil disimpan: "
                + studio.getNamaStudio());
    } else {
        System.out.println("Gagal menyimpan studio: "
                + studio.getNamaStudio());
        return;
    }
}

// Menyimpan data kursi ke database.
KursiDao kursiDao = new KursiDao();

for (Studio studio : bioskop.getDaftarStudio()) {

    boolean kursiTersimpan = kursiDao.simpan(studio);

    if (kursiTersimpan) {
        System.out.println("Kursi berhasil disimpan untuk studio: "
                + studio.getNamaStudio());
    } else {
        System.out.println("Gagal menyimpan kursi untuk studio: "
                + studio.getNamaStudio());
        return;
    }
}


// Menyimpan data jadwal ke database.
JadwalDao jadwalDao = new JadwalDao();

for (Jadwal jadwal : bioskop.getDaftarJadwal()) {

    boolean jadwalTersimpan = jadwalDao.simpan(jadwal);

    if (jadwalTersimpan) {
        System.out.println("Jadwal berhasil disimpan: "
                + jadwal.getIdJadwal());
    } else {
        System.out.println("Gagal menyimpan jadwal: "
                + jadwal.getIdJadwal());
        return;
    }
}
// Memuat kursi yang sudah dipesan dari database.
System.out.println("\nMemuat status kursi dari database...");

for (Jadwal jadwal : bioskop.getDaftarJadwal()) {

    boolean kursiTermuat =
            jadwalDao.muatKursiTerpesan(jadwal);

    if (kursiTermuat) {
        System.out.println(
                "Status kursi berhasil dimuat untuk jadwal: "
                + jadwal.getIdJadwal());
    } else {
        System.out.println(
                "Gagal memuat status kursi untuk jadwal: "
                + jadwal.getIdJadwal());
        return;
    }
}
        System.out.println("==================================");
        System.out.println("       SELAMAT DATANG DI CINEMA TICKET");
        System.out.println("==================================");

        Pelanggan pelanggan = new Pelanggan(
                "P001", "Sandi", "sandi", "12345",
                "sandi@email.com", "08123456789");

        System.out.print("Masukkan nama pemesan [" + pelanggan.getNama() + "]: ");
        String nama = scanner.nextLine().trim();
        if (!nama.isEmpty()) {
            pelanggan.setNama(nama);
        }

        // Menyimpan data pelanggan ke database.
        PelangganDao pelangganDao = new PelangganDao();

        boolean pelangganTersimpan = pelangganDao.simpan(pelanggan);

        if (pelangganTersimpan) {
            System.out.println("Data pelanggan berhasil disimpan ke database!");
        } else {
            System.out.println("Data pelanggan gagal disimpan.");
            return;
        }


        // 1. Pengguna memilih film.
        List<Film> daftarFilm = bioskop.getDaftarFilm();
        System.out.println("\n========== DAFTAR FILM ==========");
        for (int i = 0; i < daftarFilm.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarFilm.get(i).tampilkanFilm();
        }

        int pilihanFilm = bacaPilihan("Pilih film", 1, daftarFilm.size());
        Film filmDipilih = daftarFilm.get(pilihanFilm - 1);

        // 2. Tampilkan dan pilih jadwal.
        List<Jadwal> daftarJadwalFilm = new ArrayList<>();
        for (Jadwal jadwal : bioskop.getDaftarJadwal()) {
            if (jadwal.getFilm().getIdFilm().equals(filmDipilih.getIdFilm())) {
                daftarJadwalFilm.add(jadwal);
            }
        }

        System.out.println("\n========== JADWAL "
                + filmDipilih.getJudul().toUpperCase() + " ==========");

        for (int i = 0; i < daftarJadwalFilm.size(); i++) {
            Jadwal jadwal = daftarJadwalFilm.get(i);
            System.out.println((i + 1) + ". " + jadwal.getTanggal()
                    + " | " + jadwal.getJamTayang()
                    + " | " + jadwal.getStudio().getNamaStudio());
        }

        int pilihanJadwal = bacaPilihan(
                "Pilih jadwal", 1, daftarJadwalFilm.size());

        Jadwal jadwalDipilih = daftarJadwalFilm.get(pilihanJadwal - 1);

        // 3. Pengguna memilih kursi.
        System.out.println("\n========== PILIH KURSI ==========");
        System.out.println("Keterangan: TERSEDIA = dapat dipilih, TIDAK AKTIF = tidak dapat digunakan.");

        for (Kursi kursi : jadwalDipilih.getStudio().getDaftarKursi()) {
            String status = jadwalDipilih.cekKetersediaanKursi(
                    kursi.getNomorKursi())
                    ? "TERSEDIA" : "SUDAH DIPESAN";

            System.out.println("- " + kursi.getNomorKursi()
                    + " (" + status + ")");
        }

        List<String> kursiDipilih = bacaPilihanKursi(jadwalDipilih);

        PemesananService pemesananService = new PemesananService();
        Pemesanan pemesanan;

        try {
            pemesanan = pemesananService.buatPemesanan(
                    "T" + System.currentTimeMillis(),
                    pelanggan,
                    jadwalDipilih,
                    kursiDipilih
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Pemesanan tidak dapat diproses: "
                    + e.getMessage());
            return;
        }

        // Menyimpan data pemesanan ke database.
        PemesananDao pemesananDao = new PemesananDao();

        boolean pemesananTersimpan = pemesananDao.simpan(pemesanan);

        if (pemesananTersimpan) {
            System.out.println("Data pemesanan berhasil disimpan ke database!");
        } else {
            System.out.println("Data pemesanan gagal disimpan.");
            return;
    }

        // 4. Tampilkan ringkasan pemesanan.
        System.out.println("\n========== RINGKASAN PEMESANAN ==========");
        System.out.println("Nama pemesan : " + pelanggan.getNama());
        System.out.println("Film         : " + filmDipilih.getJudul());
        System.out.println("Tanggal      : " + jadwalDipilih.getTanggal());
        System.out.println("Jam          : " + jadwalDipilih.getJamTayang());
        System.out.println("Studio       : " + jadwalDipilih.getStudio().getNamaStudio());
        System.out.println("Kursi        : " + String.join(", ", kursiDipilih));
        System.out.println("Jumlah tiket : " + kursiDipilih.size());
        System.out.printf("Total bayar  : Rp%.0f%n", pemesanan.hitungTotal());

        // 5. Pengguna memilih metode pembayaran.
        System.out.println("\n========== METODE PEMBAYARAN ==========");
        System.out.println("1. Tunai");
        System.out.println("2. QRIS");

        int pilihanPembayaran = bacaPilihan(
                "Pilih metode pembayaran", 1, 2);

        MetodePembayaran metode;
        double uangDibayar;

       
    if (pilihanPembayaran == 1) {

        metode = new PembayaranTunai();

        System.out.println("\n========== PEMBAYARAN TUNAI ==========");
        uangDibayar = bacaNominalUang();

    } else {

        System.out.println("\n========== SIMULASI PEMBAYARAN QRIS ==========");
        System.out.println("1. Simulasikan pembayaran berhasil");
        System.out.println("2. Simulasikan pembayaran gagal");

        int pilihanSimulasi = bacaPilihan(
            "Pilih hasil simulasi QRIS", 1, 2);

        // Membuat objek QRIS berdasarkan hasil simulasi.
        metode = new PembayaranQRIS(pilihanSimulasi == 1);

        // QRIS tidak membutuhkan input uang tunai.
        uangDibayar = 0;
    }


        // 6. Proses pembayaran.
        PembayaranService pembayaranService = new PembayaranService();

        Pembayaran pembayaran = pembayaranService.proses(
                "PAY" + System.currentTimeMillis(),
                pemesanan,
                metode,
                uangDibayar
        );

        // Menyimpan data pembayaran ke database.
        PembayaranDao pembayaranDao = new PembayaranDao();

        boolean pembayaranTersimpan =
                pembayaranDao.simpan(pembayaran, pemesanan);

        if (pembayaranTersimpan) {
            System.out.println(
                    "Data pembayaran berhasil disimpan ke database!");
        } else {
            System.out.println(
                    "Data pembayaran gagal disimpan.");
            return;
        }


        // 7. Tampilkan bukti pembayaran.
        System.out.println("\n========== HASIL PEMBAYARAN ==========");
        pembayaran.tampilkanBuktiPembayaran();
        

        // 8. Tampilkan tiket jika pembayaran berhasil.
        if (pembayaran.getStatusPembayaran().name().equals("BERHASIL")) {

            // Menyimpan tiket ke database.
            TiketDao tiketDao = new TiketDao();

            boolean tiketTersimpan = tiketDao.simpanSemua(pemesanan);

            if (!tiketTersimpan) {
                System.out.println("Data tiket gagal disimpan.");
                return;
            }

            System.out.println(
                    "Data tiket berhasil disimpan ke database!");

            System.out.println("\n========== E-TIKET ==========");

            for (Tiket tiket : pemesanan.getDaftarTiket()) {
                tiket.tampilkanTiket();
                System.out.println("------------------------------");
            }

            System.out.println(
                    "Terima kasih telah memesan tiket di CinemaTicket!");

        } else {

            System.out.println(
                    "Pembayaran gagal. Tiket belum diterbitkan.");

            // Membatalkan pemesanan dan melepaskan kursi.
            boolean berhasilDibatalkan =
                pemesananDao.batalkan(pemesanan);

            if (berhasilDibatalkan) {
                System.out.println(
                        "Pemesanan berhasil dibatalkan.");

                System.out.println(
                        "Kursi sekarang tersedia untuk dipesan kembali.");

            } else {
                System.out.println(
                        "Pemesanan gagal dibatalkan. "
                        + "Silakan periksa database.");
            }
        }

    } // Penutup method main()

        
    // Membuat data awal bioskop.
    private static Bioskop buatDataAwal() {
        Bioskop bioskop = new Bioskop("CinemaTicket");

        Film film1 = new Film("F001", "Petualangan Teknologi",
                GenreFilm.FANTASI, 120, 13, 45000);

        Film film2 = new Film("F002", "Misteri Malam",
                GenreFilm.HOROR, 105, 17, 40000);

        Film film3 = new Film("F003", "Sahabat Selamanya",
                GenreFilm.KOMEDI, 95, 13, 35000);

        bioskop.tambahFilm(film1);
        bioskop.tambahFilm(film2);
        bioskop.tambahFilm(film3);

        Studio studio1 = new Studio("S001", "Studio 1");

        for (int i = 1; i <= 5; i++) {
            studio1.tambahKursi(new Kursi("A" + i));
        }

        bioskop.tambahStudio(studio1);

        LocalDate hariIni = LocalDate.now();

        bioskop.tambahJadwal(new Jadwal("J001", hariIni,
                LocalTime.of(13, 0), film1, studio1));

        bioskop.tambahJadwal(new Jadwal("J002", hariIni,
                LocalTime.of(19, 0), film1, studio1));

        bioskop.tambahJadwal(new Jadwal("J003", hariIni,
                LocalTime.of(16, 0), film2, studio1));

        bioskop.tambahJadwal(new Jadwal("J004", hariIni,
                LocalTime.of(20, 0), film3, studio1));

        return bioskop;
    }

    // Membaca pilihan angka dari pengguna.
    private static int bacaPilihan(
            String pesan, int minimum, int maksimum) {

        while (true) {
            System.out.print(pesan + " (" + minimum + "-" + maksimum + "): ");

            String masukan = scanner.nextLine().trim();

            try {
                int pilihan = Integer.parseInt(masukan);

                if (pilihan >= minimum && pilihan <= maksimum) {
                    return pilihan;
                }

            } catch (NumberFormatException ignored) {
                // Meminta input kembali jika bukan angka.
            }

            System.out.println("Pilihan tidak valid. Silakan masukkan angka "
                    + minimum + " sampai " + maksimum + ".");
        }
    }

    // Membaca nominal uang yang diberikan pelanggan.
    private static double bacaNominalUang() {
        while (true) {
            System.out.print("Masukkan uang pembayaran (contoh 100000): Rp");

            String masukan = scanner.nextLine().trim();

            try {
                double uang = Double.parseDouble(masukan);

                if (uang > 0) {
                    return uang;
                }

            } catch (NumberFormatException ignored) {
                // Meminta input kembali jika format angka salah.
            }

            System.out.println("Nominal tidak valid. Masukkan angka lebih dari 0.");
        }
    }

    // Membaca pilihan kursi.
    private static List<String> bacaPilihanKursi(Jadwal jadwal) {
        while (true) {
            System.out.print(
                    "Masukkan nomor kursi (pisahkan dengan koma, contoh A1,A2): ");

            String masukan = scanner.nextLine().trim();

            if (masukan.isEmpty()) {
                System.out.println("Anda harus memilih minimal satu kursi.");
                continue;
            }

            String[] bagian = masukan.split(",");
            List<String> pilihan = new ArrayList<>();
            boolean valid = true;

            for (String item : bagian) {
                String nomor = item.trim().toUpperCase();

                if (nomor.isEmpty() || pilihan.contains(nomor)) {
                    System.out.println(
                            "Input kursi kosong atau duplikat: " + nomor);
                    valid = false;
                    break;
                }

                if (!jadwal.cekKetersediaanKursi(nomor)) {
                    System.out.println("Kursi " + nomor
                            + " tidak tersedia atau tidak ditemukan.");
                    valid = false;
                    break;
                }

                pilihan.add(nomor);
            }

            if (valid) {
                return pilihan;
            }

            System.out.println("Silakan pilih ulang kursi yang tersedia.");
        }
    }
}
