# Aplikasi Pemesanan Tiket Bioskop

Program ini merupakan aplikasi sederhana untuk melakukan **pemesanan tiket film** di bioskop.  
Aplikasi dibuat menggunakan **bahasa Java** dengan konsep **class, objek, method, konstruktor, dan getter-setter**.  
Selain itu, program ini juga telah menggunakan **JavaDoc** untuk dokumentasi kode.

---

## Fitur Utama

- Menampilkan daftar film yang tersedia.
- Memesan tiket berdasarkan pilihan pengguna.
- Menghitung total harga tiket secara otomatis.
- Dapat mengulang program dengan `while(true)` hingga pengguna memilih keluar.
- Menggunakan **getter dan setter** untuk enkapsulasi data.
- Dokumentasi kode menggunakan **JavaDoc**.

---

## Teknologi yang Digunakan

- **Java 8** atau lebih baru
- IDE: IntelliJ IDEA / VS Code
- **Git dan GitHub** (untuk version control dan branch pengembangan)

---

## Cara Menjalankan Program

1. Clone repositori ini ke komputer kamu:
   ```bash
   git clone https://github.com/farrelanz06/Pemesanan_Tiket_Bioskop.git
2. Buka folder proyek di IDE kamu (IntelliJ IDEA atau VS Code).

3. Jalankan file MainApp.java.

4. Ikuti instruksi di terminal untuk memesan tiket.

---

## Contoh Tampilan Output
    ====MOVIE LIST====
    1. Avengers: Infinity War (20.00 WIB) | Rp50000
    2. Interstellar (18.00 WIB) | Rp45000
    2. Fast & Furious (19.30 WIB) | Rp30000
    Choose movie :
    1
    Title: Avengers: Infinity War
    Genre: Action
    Price: 50000
    Seat number: A1-A10
    Available seats: 10
    Time playing: 20.00 WIB

    ====BOOKING==== 

    Enter number of tickets :
    3

    Ticket Price Total: Rp150000
    Tax (10%): Rp15000.0
    Total to Pay: Rp165000.0
    Enter your money :
    165000
    Ticket booked!
    Movie: Avengers: Infinity War
    Tickets bought: 3
    Total payment (with 10% tax): 165000.0
    Remaining seats: 7