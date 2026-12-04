
# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**
* **Nama:** Muhammad Akbar
* **NIM:** 264107020029
* **Kelas / No. Presensi:** TI-1D/21

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami penggunaan fungsi `static` pada Java dengan parameter dan mengembalikan nilai.
2. Mahasiswa mampu membuat program menggunakan fungsi `static` dan mengeksekusi fungsi tersebut.
3. Mahasiswa mampu menggunakan parameter `varargs` dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi[cite: 24].

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Membuat program pada class `Kafe21` yang berisi fungsi `Menu()` bertipe `void` tanpa parameter untuk menampilkan daftar menu resto kafe, kemudian memanggilnya dari dalam fungsi `main`[cite: 24].

#### 2.1.1 Kode Program Java
```java
class Kafe21 {
public 
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang anda inginkan");
    }

    public static void main(String[] args) {
        Menu();    
    }

}
d
``

#### 2.1.2 Hasil Running / Screenshot Output

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe (misalnya `jumlahMenu()` yang mengembalikan nilai 6).


* **Jawab:**
 

* **Pertanyaan 2:** Panggil fungsi `Menu()` sebanyak tiga kali di dalam fungsi `main`, lalu jalankan program. Bandingkan dengan cara menampilkan daftar menu tiga kali dengan menulis langsung perintahnya di `main` tanpa fungsi: berapa baris kode yang harus ditulis pada masing-masing cara? Apa keuntungan menggunakan fungsi?


* **Jawab:**
 

* **Pertanyaan 3:** Hapus kata kunci `static` pada fungsi `Menu()`, lalu kompilasi program. Pesan error apa yang muncul? Jelaskan mengapa error tersebut terjadi.


* **Jawab:**
 

* **Pertanyaan 4:** Pindahkan deklarasi fungsi `Menu()` ke bawah fungsi `main`, lalu jalankan program. Apakah hasilnya berubah? Uraikan alur eksekusi program, mulai dari program dijalankan sampai daftar menu tampil di layar, lalu jelaskan mengapa urutan penulisan fungsi di dalam class tidak memengaruhi urutan eksekusinya.


* **Jawab:**



---

### 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

Memodifikasi fungsi `Menu()` pada class `Kafe21` agar menerima dua parameter (`String namaPelanggan` dan `boolean isMember`) untuk menampilkan sapaan khusus serta informasi diskon 10% bagi pelanggan yang berstatus member.

#### 2.2.1 Kode Program Java

```java


```

#### 2.2.2 Hasil Running / Screenshot Output

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah kegunaan parameter di dalam fungsi? Jelaskan dengan mengacu pada parameter `namaPelanggan` dan `isMember` pada fungsi `Menu()`: bagaimana nilai yang dikirim dari `main` memengaruhi output? Bandingkan hasil `Menu("Andi", true)` dan `Menu("Budi", false)` pada langkah 4.


* **Jawab:**


* **Pertanyaan 2:** Jelaskan perbedaan antara parameter dan argumen dengan menunjuk langsung pada deklarasi `Menu(String namaPelanggan, boolean isMember)` dan pemanggilan `Menu("Andi", true)`.


* **Jawab:**


* **Pertanyaan 3:** Coba dua pemanggilan berikut secara bergantian: `Menu()` dan `Menu(true, "Andi")`. Tuliskan pesan error yang muncul untuk masing-masing pemanggilan. Berdasarkan kedua error tersebut, aturan apa saja yang harus dipenuhi argumen ketika memanggil sebuah fungsi?


* **Jawab:**


* **Pertanyaan 4:** Modifikasi program sebagai berikut:
a. Tambahkan parameter `jamKunjung` (`int`) pada fungsi `Menu()`. Jika `jamKunjung` bernilai 14 sampai 16, tampilkan pesan `"Happy Hour! Diskon 20% untuk semua minuman"`.
b. Ubah fungsi `main` agar nama pelanggan, status member (`y/n`), dan jam kunjung dibaca dari keyboard menggunakan `Scanner`, lalu dikirim sebagai argumen ke `Menu()`.
c. Uji program untuk pelanggan `"Budi"` yang merupakan member dan datang pukul 15.


* **Jawab:**


```java


```


Hasil run:
* **Pertanyaan 5:** Perhatikan potongan kode fungsi `ubahNama()`. Tuliskan output yang dihasilkan, lalu jelaskan mengapa perubahan nilai `nama` di dalam fungsi `ubahNama()` tidak memengaruhi variabel `nama` di fungsi `main`. Berdasarkan hasil tersebut, apakah parameter sama dengan variabel di `main`? Jelaskan.


* **Jawab:**



---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Menambahkan fungsi `hitungTotalHarga21(int pilihanMenu, int banyakItem)` pada class `Kafe21` yang mengembalikan nilai total harga pesanan (`int`) berdasarkan array daftar harga menu dan jumlah porsi yang dipesan oleh pengguna.

#### 2.3.1 Kode Program Java

```java


```

#### 2.3.2 Hasil Running / Screenshot Output

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi `hitungTotalHarga21` serta arti masing-masing parameter dalam konteks program kafe. Bandingkan dengan fungsi `Menu()` yang bertipe `void`. Kapan suatu fungsi membutuhkan nilai kembalian dan kapan tidak?


* **Jawab:**


* **Pertanyaan 2:** Lakukan dua percobaan berikut, lalu bandingkan hasilnya:
a. Panggil `hitungTotalHarga21` tanpa menyimpan nilai kembaliannya ke variabel `totalBayar`.
b. Hapus baris `return hargaTotal;` lalu kompilasi.
Mana yang menimbulkan error dan mana yang tidak? Apa yang dapat disimpulkan tentang aturan penggunaan `return`?


* **Jawab:**


* **Pertanyaan 3:** Jalankan program lalu masukkan nomor menu `7`, kemudian `0`. Error apa yang muncul dan apa penyebabnya? Selanjutnya, modifikasi program agar:
a. pengguna dapat memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus) dan program menampilkan total keseluruhan pesanan;
b. nomor menu di luar 1 sampai 6 ditolak dengan pesan `"Menu tidak tersedia"`.


* **Jawab:**


```java


```


Hasil run:
* **Pertanyaan 4:** Buat fungsi baru `hitungDiskon(int total, String kodePromo, boolean isMember)` yang mengembalikan nominal diskon:
a. Jika `kodePromo` adalah `"DISKON50"`, diskonnya 50%. Jika `"DISKON30"`, diskonnya 30%. Selain itu, tampilkan `"Kode promo invalid"` dan tidak ada diskon dari kode promo.
b. Pelanggan member mendapat tambahan diskon 10%.
c. Fungsi `main` menampilkan total harga, besar diskon, dan total yang harus dibayar.


* **Jawab:**


```java


```


Hasil run:

---

### 2.4 Percobaan 4: Fungsi Varargs

Membuat class `PengunjungCafe21` yang memanfaatkan parameter *varargs* (`String... namaPengunjung`) untuk menampilkan daftar nama pengunjung dengan jumlah argumen yang fleksibel saat dipanggil di `main`.

#### 2.4.1 Kode Program Java

```java


```

#### 2.4.2 Hasil Running / Screenshot Output

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jelaskan arti penulisan parameter `String... namaPengunjung` pada Percobaan 4. Berapa banyak argumen yang boleh dikirim ke fungsi tersebut? Buktikan dengan memanggil `daftarPengunjung()` tanpa argumen: apakah program error saat kompilasi, error saat dijalankan, atau tetap berjalan? Bagaimana outputnya?


* **Jawab:**


* **Pertanyaan 2:** Di dalam fungsi, `namaPengunjung` diperlakukan sebagai array. Buktikan hal tersebut dengan dua cara berikut:
a. Modifikasi fungsi `daftarPengunjung` menggunakan perulangan `for-each`.
b. Jalankan pemanggilan dengan mengirimkan array `String[] tamu = {"Ali", "Budi", "Citra"};` ke `daftarPengunjung(tamu)`.
Apa yang dapat disimpulkan tentang hubungan antara parameter *varargs* dan array?


* **Jawab:**


```java


```


* **Pertanyaan 3:** Ubah fungsi menjadi `daftarPengunjung(int nomorMeja, String... namaPengunjung)` sehingga dapat menampilkan nomor meja beserta daftar pengunjungnya. Kemudian coba ubah deklarasinya menjadi `(String... namaPengunjung, int nomorMeja)` dan `(String... namaPengunjung, int... nomorMeja)`, lalu kompilasi. Berdasarkan hasilnya, sebutkan dua aturan penulisan parameter *varargs* di Java.


* **Jawab:**


* **Pertanyaan 4:** Buat fungsi `hitungTotalBelanja(int... harga)` yang mengembalikan jumlah seluruh harga yang dikirimkan. Uji fungsi tersebut dengan 1, 3, dan 5 argumen, lalu tampilkan hasilnya di fungsi `main`.


* **Jawab:**


```java


```


Hasil run:

---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Membandingkan pembuatan program penghitung luas persegi panjang dan volume balok pada class `HitungBalok21` antara pendekatan prosedural tanpa fungsi dengan pendekatan modular menggunakan fungsi `hitungLuas` dan `hitungVolume`.

#### 2.5.1 Kode Program Java

**Versi Tanpa Fungsi**

```java


```

**Versi Dengan Fungsi**

```java


```

#### 2.5.2 Hasil Running / Screenshot Output

#### 2.5.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jalankan program `HitungBalok21` versi tanpa fungsi dan versi dengan fungsi menggunakan input panjang = 4, lebar = 3, dan tinggi = 5. Apakah outputnya sama? Uraikan urutan eksekusi pada versi dengan fungsi, mulai dari program dijalankan sampai luas persegi panjang dan volume balok tampil, termasuk saat fungsi `hitungLuas` dipanggil dari dalam `hitungVolume`.


* **Jawab:**


* **Pertanyaan 2:** Perhatikan program `LacakFungsi`. Tanpa menjalankannya, tuliskan output program tersebut, lalu jalankan untuk memeriksa jawaban Anda. Jelaskan urutan pemanggilan fungsi yang terjadi pada baris 18 sampai 21.


* **Jawab:**


* **Pertanyaan 3:** Fungsi `hitungVolume` dideklarasikan dengan urutan parameter `(int tinggi, int a, int b)` dan dipanggil dengan `hitungVolume(t, p, l)`. Jika pemanggilan diubah menjadi `hitungVolume(p, l, t)`, apakah hasilnya berbeda? Mengapa? Berikan satu contoh fungsi lain yang hasilnya menjadi salah jika urutan argumennya tertukar. Apakah compiler dapat mendeteksi kesalahan tersebut? Bandingkan dengan pemanggilan `Menu(true, "Andi")` di Percobaan 2.


* **Jawab:**


* **Pertanyaan 4:** Tambahkan fungsi `hitungLuasPermukaanBalok(int p, int l, int t)` yang memanfaatkan fungsi `hitungLuas`. Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda. Bandingkan jika hal yang sama dilakukan pada versi tanpa fungsi: versi mana yang kodenya lebih ringkas dan lebih mudah diperbaiki jika ada rumus yang salah? Jelaskan alasannya.


* **Jawab:**


```java


```


Hasil run:

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Program bangun ruang `TabungKerucut21` (Presensi Ganjil - No. 21) yang memuat fungsi `luasLingkaran`, `volumeTabung`, `luasPermukaanTabung`, dan `volumeKerucut` dengan menu perulangan
* [x] **Tugas 2:** Program pengelolaan bank sampah `BankSampah21` menggunakan fungsi `inputSetoran`, `tampilSetoran`, `totalSetoran`, `hitungSaldo`, dan `nasabahTerbanyak`
* [x] **Tugas 3:** Program rekap usaha laundry `RekapLaundry21` menggunakan array 2 dimensi dan 1 dimensi beserta fungsi-fungsi pengolahan dan statistik layanan/hari (versi statis 4×6 maupun dinamis sesuai input pengguna)



### 3.1 Implementasi Kode Tugas

#### Tugas 1 - TabungKerucut21 (Presensi Ganjil)

```java


```

Hasil run:


#### Tugas 2 - BankSampah21

```java


```

Hasil run:


#### Tugas 3 - RekapLaundry21

**Bagian A (Data Tetap 4 Layanan × 6 Hari)**

```java


```

**Bagian B (Modifikasi Input Dinamis)**

```java


```

Hasil run:


---

## 4: KESIMPULAN

