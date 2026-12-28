# CinemaTicket

Aplikasi pemesanan tiket bioskop sederhana berbasis Java 17. Proyek ini menggunakan OOP dan menyimpan data sementara di memori (belum memakai database).

## Fitur contoh
- Data film, studio, jadwal, dan kursi.
- Pemesanan satu atau beberapa kursi.
- Validasi kursi berdasarkan jadwal agar kursi yang sama tidak dipesan dua kali pada jadwal yang sama.
- Pembayaran simulasi tunai dan QRIS.
- Pembuatan tiket dan riwayat transaksi.
- Contoh penggunaan Console melalui `Main.java`.

## Teknologi
- Java 17 atau lebih baru
- VS Code (opsional)

## Struktur
```text
CinemaTicket/
├── README.md
└── src/cinematicket/
    ├── Main.java
    ├── model/
    ├── interfaces/
    ├── enums/
    └── service/
```

## Menjalankan di Windows (PowerShell atau terminal VS Code)
Buka terminal di folder utama proyek, lalu jalankan:

```bash
javac -d out -sourcepath src src/cinematicket/Main.java
java -cp out cinematicket.Main
```

## Catatan
- Pembayaran hanya simulasi, tidak terhubung ke bank atau payment gateway.
- Data disimpan di memori dan akan hilang ketika program ditutup.
- Username dan password pada contoh hanya untuk latihan; jangan gunakan penyimpanan password seperti ini untuk aplikasi nyata.


javac -d out -cp "lib/*" -sourcepath src src/cinematicket/Main.java

java -cp "out;lib/*" cinematicket.Main
