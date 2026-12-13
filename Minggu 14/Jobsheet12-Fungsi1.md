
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
3. Mahasiswa mampu menggunakan parameter `varargs` dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Membuat program pada class `Kafe21` yang berisi fungsi `Menu()` bertipe `void` tanpa parameter untuk menampilkan daftar menu resto kafe, kemudian memanggilnya dari dalam fungsi `main`.

#### 2.1.1 Kode Program Java
```java
public class Kafe21 {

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
```

#### 2.1.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 1](img/1.1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe (misalnya `jumlahMenu()` yang mengembalikan nilai 6).


* **Jawab:** **Tidak.** Fungsi tanpa parameter tetap dapat mengembalikan nilai dengan menuliskan tipe data kembaliannya (seperti `int`, `String`, atau `double`) dan menggunakan statement `return`. Contohnya:

  ```java
  public static int jumlahMenu() {
      return 6;
  }
  ```


* **Pertanyaan 2:** Panggil fungsi `Menu()` sebanyak tiga kali di dalam fungsi `main`, lalu jalankan program. Bandingkan dengan cara menampilkan daftar menu tiga kali dengan menulis langsung perintahnya di `main` tanpa fungsi: berapa baris kode yang harus ditulis pada masing-masing cara? Apa keuntungan menggunakan fungsi?


* **Jawab:**
  * **Tanpa fungsi:** 9 baris `System.out.println(...)` harus ditulis ulang 3 kali di `main`, sehingga membutuhkan **27 baris** perintah cetak.
  * **Dengan fungsi:** 9 baris `System.out.println(...)` cukup ditulis 1 kali di dalam `Menu()`, lalu di `main` cukup memanggil `Menu();` sebanyak **3 baris** (total hanya **12 baris** isi perintah cetak dan pemanggilan).
  * **Keuntungan fungsi:** Kode lebih ringkas, dapat digunakan berulang kali (*reusable*), lebih mudah dibaca, dan lebih mudah diperbaiki karena perubahan cukup dilakukan di satu tempat.


* **Pertanyaan 3:** Hapus kata kunci `static` pada fungsi `Menu()`, lalu kompilasi program. Pesan error apa yang muncul? Jelaskan mengapa error tersebut terjadi.


* **Jawab:** Muncul error kompilasi: `error: non-static method Menu() cannot be referenced from a static context`. Error ini terjadi karena fungsi `main` bersifat `static` (milik class), sehingga tidak bisa memanggil langsung fungsi non-`static` (`Menu()`) tanpa membuat objek dari class `Kafe21` terlebih dahulu.


* **Pertanyaan 4:** Pindahkan deklarasi fungsi `Menu()` ke bawah fungsi `main`, lalu jalankan program. Apakah hasilnya berubah? Uraikan alur eksekusi program, mulai dari program dijalankan sampai daftar menu tampil di layar, lalu jelaskan mengapa urutan penulisan fungsi di dalam class tidak memengaruhi urutan eksekusinya.


* **Jawab:** **Hasilnya tidak berubah.**
  * **Alur eksekusi:** Program selalu dimulai dari fungsi `main` → `main` memanggil `Menu()` → eksekusi berpindah ke isi fungsi `Menu()` dan mencetak seluruh daftar menu → selesai dari `Menu()`, eksekusi kembali ke `main` lalu program berakhir.
  * **Alasan:** Compiler Java membaca seluruh deklarasi fungsi di dalam class terlebih dahulu, dan urutan eksekusi ditentukan sepenuhnya oleh **urutan pemanggilan** dari `main`, bukan posisi atas/bawah penulisan fungsi di dalam class.



---

### 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

Memodifikasi fungsi `Menu()` pada class `Kafe21` agar menerima dua parameter (`String namaPelanggan` dan `boolean isMember`) untuk menampilkan sapaan khusus serta informasi diskon 10% bagi pelanggan yang berstatus member.

#### 2.2.1 Kode Program Java

```java
public class KafeP221 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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
        Menu("Andi", true);    
    }

}

```

#### 2.2.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 2](img/2.1.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah kegunaan parameter di dalam fungsi? Jelaskan dengan mengacu pada parameter `namaPelanggan` dan `isMember` pada fungsi `Menu()`: bagaimana nilai yang dikirim dari `main` memengaruhi output? Bandingkan hasil `Menu("Andi", true)` dan `Menu("Budi", false)` pada langkah 4.


* **Jawab:** Parameter berguna untuk menerima data masukan dari pemanggil fungsi agar output fungsi bersifat dinamis sesuai nilai yang dikirim. `namaPelanggan` digunakan untuk menampilkan nama pada kalimat sapaan, sedangkan `isMember` menentukan apakah pesan diskon 10% member ditampilkan atau tidak.
  * `Menu("Andi", true)` menampilkan sapaan untuk Andi, **menampilkan** pesan diskon 10% member, lalu daftar menu.
  * `Menu("Budi", false)` menampilkan sapaan untuk Budi, **tidak menampilkan** pesan diskon member, lalu langsung daftar menu.


* **Pertanyaan 2:** Jelaskan perbedaan antara parameter dan argumen dengan menunjuk langsung pada deklarasi `Menu(String namaPelanggan, boolean isMember)` dan pemanggilan `Menu("Andi", true)`.


* **Jawab:**
  * **Parameter** adalah variabel penerima nilai yang ditulis pada deklarasi fungsi, yaitu `String namaPelanggan` dan `boolean isMember` pada `Menu(String namaPelanggan, boolean isMember)`.
  * **Argumen** adalah nilai nyata yang dikirim saat fungsi dipanggil, yaitu `"Andi"` dan `true` pada `Menu("Andi", true)`.


* **Pertanyaan 3:** Coba dua pemanggilan berikut secara bergantian: `Menu()` dan `Menu(true, "Andi")`. Tuliskan pesan error yang muncul untuk masing-masing pemanggilan. Berdasarkan kedua error tersebut, aturan apa saja yang harus dipenuhi argumen ketika memanggil sebuah fungsi?


* **Jawab:**
  * Pemanggilan `Menu()`: `error: method Menu in class KafeP221 cannot be applied to given types; required: String,boolean; found: no arguments; reason: actual and formal argument lists differ in length`.
  * Pemanggilan `Menu(true, "Andi")`: `error: incompatible types: boolean cannot be converted to String` (tipe argumen tidak sesuai urutan parameter).
  * **Aturan argumen:** (1) **Jumlah** argumen harus sama dengan jumlah parameter, (2) **tipe data** argumen harus cocok dengan tipe parameter, dan (3) **urutan** argumen harus sesuai dengan urutan parameter.


* **Pertanyaan 4:** Modifikasi program sebagai berikut:
a. Tambahkan parameter `jamKunjung` (`int`) pada fungsi `Menu()`. Jika `jamKunjung` bernilai 14 sampai 16, tampilkan pesan `"Happy Hour! Diskon 20% untuk semua minuman"`.
b. Ubah fungsi `main` agar nama pelanggan, status member (`y/n`), dan jam kunjung dibaca dari keyboard menggunakan `Scanner`, lalu dikirim sebagai argumen ke `Menu()`.
c. Uji program untuk pelanggan `"Budi"` yang merupakan member dan datang pukul 15.


* **Jawab:**


```java
import java.util.Scanner;

public class KafeP221 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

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
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member? (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamKunjung = sc.nextInt();

        Menu(nama, isMember, jamKunjung);
        sc.close();
    }
}
```


Hasil run:

![Gambar Output Percobaan 2](img/2.2.png)

* **Pertanyaan 5:** Perhatikan potongan kode fungsi `ubahNama()`. Tuliskan output yang dihasilkan, lalu jelaskan mengapa perubahan nilai `nama` di dalam fungsi `ubahNama()` tidak memengaruhi variabel `nama` di fungsi `main`. Berdasarkan hasil tersebut, apakah parameter sama dengan variabel di `main`? Jelaskan.


* **Jawab:**
  * **Output yang dihasilkan:**
    ```text
    Di dalam fungsi: Tamu
    Di main: Andi
    ```
  * Perubahan nilai `nama` di dalam `ubahNama()` tidak memengaruhi variabel `nama` di `main` karena Java menerapkan mekanisme ***pass-by-value***: yang dikirim ke fungsi hanyalah salinan nilainya (dan `String` bersifat *immutable*). Jadi ketika parameter `nama` diberi nilai baru (`"Tamu"`) di dalam `ubahNama()`, variabel `nama` di `main` tetap menyimpan nilai awalnya (`"Andi"`).
  * **Tidak**, parameter tidak sama dengan variabel di `main`; parameter adalah variabel lokal terpisah yang hanya hidup di dalam lingkup fungsi tersebut.



---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Menambahkan fungsi `hitungTotalHarga21(int pilihanMenu, int banyakItem)` pada class `Kafe21` yang mengembalikan nilai total harga pesanan (`int`) berdasarkan array daftar harga menu dan jumlah porsi yang dipesan oleh pengguna.

#### 2.3.1 Kode Program Java

```java
import java.util.Scanner;

public class KafeP321 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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

    public static int hitungTotalHarga21 (int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);
        
        System.out.println("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalHarga21(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        sc.close();
    }

}

```

#### 2.3.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 3](img/3.1.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi `hitungTotalHarga21` serta arti masing-masing parameter dalam konteks program kafe. Bandingkan dengan fungsi `Menu()` yang bertipe `void`. Kapan suatu fungsi membutuhkan nilai kembalian dan kapan tidak?


* **Jawab:**
  * **Tipe nilai kembalian:** `int` (total harga pesanan dalam rupiah).
  * **Parameter:** `int pilihanMenu` (nomor menu yang dipilih, 1–6) dan `int banyakItem` (jumlah porsi/item yang dipesan).
  * **Perbandingan:** `Menu()` bertipe `void` karena hanya menjalankan aksi menampilkan teks tanpa mengembalikan data, sedangkan `hitungTotalHarga21` mengembalikan hasil perhitungan (`int`) ke `main`.
  * **Penggunaan:** Fungsi membutuhkan nilai kembalian jika hasilnya akan dipakai/diolah lagi oleh pemanggil (disimpan ke variabel, dihitung lanjut, dll.), dan bertipe `void` jika hanya menjalankan perintah/aksi tampilan.


* **Pertanyaan 2:** Lakukan dua percobaan berikut, lalu bandingkan hasilnya:
a. Panggil `hitungTotalHarga21` tanpa menyimpan nilai kembaliannya ke variabel `totalBayar`.
b. Hapus baris `return hargaTotal;` lalu kompilasi.
Mana yang menimbulkan error dan mana yang tidak? Apa yang dapat disimpulkan tentang aturan penggunaan `return`?


* **Jawab:**
  * **a. Tidak menimbulkan error:** Program tetap berjalan normal, tetapi nilai yang dikembalikan fungsi terbuang begitu saja karena tidak disimpan.
  * **b. Menimbulkan error kompilasi:** `error: missing return statement`.
  * **Kesimpulan:** Fungsi bertipe non-`void` **wajib** memiliki statement `return` dengan tipe data yang sesuai, sedangkan pemanggil fungsi boleh menyimpan maupun mengabaikan nilai kembaliannya.


* **Pertanyaan 3:** Jalankan program lalu masukkan nomor menu `7`, kemudian `0`. Error apa yang muncul dan apa penyebabnya? Selanjutnya, modifikasi program agar:
a. pengguna dapat memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus) dan program menampilkan total keseluruhan pesanan;
b. nomor menu di luar 1 sampai 6 ditolak dengan pesan `"Menu tidak tersedia"`.


* **Jawab:** Muncul error **`ArrayIndexOutOfBoundsException`** (`Index 6 out of bounds` saat input `7`, dan `Index -1 out of bounds` saat input `0`) karena `hargaItems[pilihanMenu - 1]` mengakses indeks di luar rentang array `hargaItems` (`0` sampai `5`).


```java
import java.util.Scanner;

public class KafeP321 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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

    public static int hitungTotalHarga21(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        int totalKeseluruhan = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                sc.nextLine();
                System.out.print("Ingin memesan menu lain? (y/n): ");
                lanjut = sc.nextLine();
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            sc.nextLine();

            totalKeseluruhan += hitungTotalHarga21(pilihanMenu, banyakItem);

            System.out.print("Ingin memesan menu lain? (y/n): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\nTotal keseluruhan pesanan Anda: Rp" + totalKeseluruhan);
        sc.close();
    }
}
```


Hasil run:

![Gambar Output Percobaan 3](img/3.2.png)


* **Pertanyaan 4:** Buat fungsi baru `hitungDiskon(int total, String kodePromo, boolean isMember)` yang mengembalikan nominal diskon:
a. Jika `kodePromo` adalah `"DISKON50"`, diskonnya 50%. Jika `"DISKON30"`, diskonnya 30%. Selain itu, tampilkan `"Kode promo invalid"` dan tidak ada diskon dari kode promo.
b. Pelanggan member mendapat tambahan diskon 10%.
c. Fungsi `main` menampilkan total harga, besar diskon, dan total yang harus dibayar.


* **Jawab:**


```java
import java.util.Scanner;

public class KafeP321 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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

    public static int hitungTotalHarga21(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", isMember);

        int totalHarga = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                sc.nextLine();
                System.out.print("Ingin memesan menu lain? (y/n): ");
                lanjut = sc.nextLine();
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            sc.nextLine();

            totalHarga += hitungTotalHarga21(pilihanMenu, banyakItem);

            System.out.print("Ingin memesan menu lain? (y/n): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int besarDiskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - besarDiskon;

        System.out.println("\nTotal harga          : Rp" + totalHarga);
        System.out.println("Besar diskon         : Rp" + besarDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);
        sc.close();
    }
}
```


Hasil run:

![Gambar Output Percobaan 3](img/3.3.png)

---

### 2.4 Percobaan 4: Fungsi Varargs

Membuat class `PengunjungCafe21` yang memanfaatkan parameter *varargs* (`String... namaPengunjung`) untuk menampilkan daftar nama pengunjung dengan jumlah argumen yang fleksibel saat dipanggil di `main`.

#### 2.4.1 Kode Program Java

```java
class PengunjungCafe21 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    } 
}



```

#### 2.4.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 4](img/4.1.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jelaskan arti penulisan parameter `String... namaPengunjung` pada Percobaan 4. Berapa banyak argumen yang boleh dikirim ke fungsi tersebut? Buktikan dengan memanggil `daftarPengunjung()` tanpa argumen: apakah program error saat kompilasi, error saat dijalankan, atau tetap berjalan? Bagaimana outputnya?


* **Jawab:** `String... namaPengunjung` adalah parameter ***varargs*** (*variable-length arguments*) bertipe `String` yang memungkinkan fungsi menerima jumlah argumen yang fleksibel (**0, 1, atau lebih**). Saat `daftarPengunjung()` dipanggil tanpa argumen, program **tidak error saat kompilasi maupun saat dijalankan (tetap berjalan normal)**; `namaPengunjung` menjadi array kosong (panjang `0`) sehingga outputnya hanya mencetak `"Daftar Nama Pengunjung:"` tanpa daftar nama di bawahnya.


* **Pertanyaan 2:** Di dalam fungsi, `namaPengunjung` diperlakukan sebagai array. Buktikan hal tersebut dengan dua cara berikut:
a. Modifikasi fungsi `daftarPengunjung` menggunakan perulangan `for-each`.
b. Jalankan pemanggilan dengan mengirimkan array `String[] tamu = {"Ali", "Budi", "Citra"};` ke `daftarPengunjung(tamu)`.
Apa yang dapat disimpulkan tentang hubungan antara parameter *varargs* dan array?


* **Jawab:** Kesimpulannya, parameter *varargs* secara internal diperlakukan sebagai **array 1 dimensi** oleh Java, sehingga dapat diproses dengan `for-each`, `.length`, maupun langsung menerima argumen berupa array bertipe sama.


```java
class PengunjungCafe21 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}
```


* **Pertanyaan 3:** Ubah fungsi menjadi `daftarPengunjung(int nomorMeja, String... namaPengunjung)` sehingga dapat menampilkan nomor meja beserta daftar pengunjungnya. Kemudian coba ubah deklarasinya menjadi `(String... namaPengunjung, int nomorMeja)` dan `(String... namaPengunjung, int... nomorMeja)`, lalu kompilasi. Berdasarkan hasilnya, sebutkan dua aturan penulisan parameter *varargs* di Java.


* **Jawab:**

```java
class PengunjungCafe21 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja ke-" + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
    }
}
```

Jika diubah menjadi `(String... namaPengunjung, int nomorMeja)` atau `(String... namaPengunjung, int... nomorMeja)`, kompilasi gagal dengan error *varargs parameter must be the last parameter*. **Dua aturan penulisan *varargs*:**
1. Parameter *varargs* **wajib diletakkan di posisi paling akhir** pada daftar parameter fungsi.
2. Dalam satu fungsi **hanya boleh terdapat maksimal satu** parameter *varargs*.


* **Pertanyaan 4:** Buat fungsi `hitungTotalBelanja(int... harga)` yang mengembalikan jumlah seluruh harga yang dikirimkan. Uji fungsi tersebut dengan 1, 3, dan 5 argumen, lalu tampilkan hasilnya di fungsi `main`.


* **Jawab:**


```java
class PengunjungCafe21 {

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total (1 item) : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total (3 item) : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total (5 item) : Rp" + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}
```


Hasil run:

![Gambar Output Percobaan 4](img/4.2.png)

---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Membandingkan pembuatan program penghitung luas persegi panjang dan volume balok pada class `HitungBalok21` antara pendekatan prosedural tanpa fungsi dengan pendekatan modular menggunakan fungsi `hitungLuas` dan `hitungVolume`.

#### 2.5.1 Kode Program Java

**Versi Tanpa Fungsi**

```java

import java.util.Scanner;

public class HitungBalok21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = sc.nextInt();

        System.out.println("Masukkan lebar");
        l = sc.nextInt();

        System.out.println("Masukkan tinggi");
        t = sc.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        sc.close();
    }
}


```

**Versi Dengan Fungsi**

```java
import java.util.Scanner;

public class HitungBalok21 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = sc.nextInt();

        System.out.println("Masukkan lebar");
        l = sc.nextInt();

        System.out.println("Masukkan tinggi");
        t = sc.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + vol);

        sc.close();
    }
}
```

#### 2.5.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 5](img/5.1.png)

#### 2.5.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jalankan program `HitungBalok21` versi tanpa fungsi dan versi dengan fungsi menggunakan input panjang = 4, lebar = 3, dan tinggi = 5. Apakah outputnya sama? Uraikan urutan eksekusi pada versi dengan fungsi, mulai dari program dijalankan sampai luas persegi panjang dan volume balok tampil, termasuk saat fungsi `hitungLuas` dipanggil dari dalam `hitungVolume`.


* **Jawab:** **Ya, outputnya sama**, yaitu `Luas persegi panjang adalah 12` dan `Volume balok adalah 60`.
  * **Urutan eksekusi versi dengan fungsi:**
    1. Eksekusi dimulai dari `main`, membaca input `p = 4`, `l = 3`, `t = 5`.
    2. `main` memanggil `hitungLuas(4, 3)` → menghitung `4 * 3 = 12` → mengembalikan `12` ke `L` → mencetak `"Luas persegi panjang adalah 12"`.
    3. `main` memanggil `hitungVolume(5, 4, 3)` → di dalam `hitungVolume`, dipanggil `hitungLuas(4, 3)` → `hitungLuas` mengembalikan `12` → `hitungVolume` menghitung `12 * 5 = 60` → mengembalikan `60` ke `vol`.
    4. `main` mencetak `"Volume balok adalah 60"`, menutup `Scanner`, lalu program berakhir.


* **Pertanyaan 2:** Perhatikan program `LacakFungsi`. Tanpa menjalankannya, tuliskan output program tersebut, lalu jalankan untuk memeriksa jawaban Anda. Jelaskan urutan pemanggilan fungsi yang terjadi pada baris 18 sampai 21.


* **Jawab:**
  * **Output yang dihasilkan:**
    ```text
    8 6 4 2 
    3 1 
    ```
  * **Urutan pemanggilan fungsi (baris 18–21):**
    1. **Baris 18 (`int a = kali2(3);`):** Memanggil `kali2(3)` → mengembalikan `3 * 2 = 6` → disimpan ke `a = 6`.
    2. **Baris 19 (`int b = tambah(a, kali2(1));`):** Argumen dievaluasi dulu: memanggil `kali2(1)` → mengembalikan `2`; lalu memanggil `tambah(6, 2)` → mengembalikan `8` → disimpan ke `b = 8`.
    3. **Baris 20 (`cetak(b);`):** Memanggil `cetak(8)` → menjalankan loop mundur dari `8` berkurang `2` selama `i > 0` → mencetak `8 6 4 2 ` lalu pindah baris.
    4. **Baris 21 (`cetak(tambah(b, -a) + 1);`):** Memanggil `tambah(8, -6)` → mengembalikan `2` → ditambah `1` menjadi `3` → memanggil `cetak(3)` → mencetak `3 1 ` lalu pindah baris.


* **Pertanyaan 3:** Fungsi `hitungVolume` dideklarasikan dengan urutan parameter `(int tinggi, int a, int b)` dan dipanggil dengan `hitungVolume(t, p, l)`. Jika pemanggilan diubah menjadi `hitungVolume(p, l, t)`, apakah hasilnya berbeda? Mengapa? Berikan satu contoh fungsi lain yang hasilnya menjadi salah jika urutan argumennya tertukar. Apakah compiler dapat mendeteksi kesalahan tersebut? Bandingkan dengan pemanggilan `Menu(true, "Andi")` di Percobaan 2.


* **Jawab:**
  * **Hasilnya tidak berbeda (tetap sama)** karena perkalian bersifat komutatif (`(l * t) * p = (p * l) * t = 60`).
  * **Contoh fungsi yang salah jika urutan tertukar:** `hitungBagi(double pembilang, double penyebut)` atau `hitungSelisih(int a, int b)` — misalnya `hitungSelisih(10, 3) = 7`, sedangkan jika tertukar menjadi `hitungSelisih(3, 10) = -7`.
  * **Deteksi compiler:** Compiler **tidak dapat mendeteksi** kesalahan ini karena tipe data argumennya sama (hanya menimbulkan *logic error*). Berbeda dengan `Menu(true, "Andi")` di Percobaan 2 yang **langsung terdeteksi sebagai compile error** karena tipe data `boolean` dan `String` tidak cocok dengan urutan parameternya.


* **Pertanyaan 4:** Tambahkan fungsi `hitungLuasPermukaanBalok(int p, int l, int t)` yang memanfaatkan fungsi `hitungLuas`. Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda. Bandingkan jika hal yang sama dilakukan pada versi tanpa fungsi: versi mana yang kodenya lebih ringkas dan lebih mudah diperbaiki jika ada rumus yang salah? Jelaskan alasannya.


* **Jawab:** **Versi dengan fungsi lebih ringkas dan jauh lebih mudah diperbaiki**, karena rumus luas permukaan dan volume cukup ditulis satu kali di dalam fungsi lalu dipanggil berulang kali untuk 3 balok. Jika ada rumus yang salah, perbaikan cukup dilakukan di satu tempat pada fungsinya, tidak perlu mengubah di 3 tempat seperti versi tanpa fungsi.


```java
import java.util.Scanner;

public class HitungBalok21 {

    static int hitungLuas(int pjg, int lb) {
        return pjg * lb;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        return hitungLuas(a, b) * tinggi;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Balok ke-" + i + " ---");
            System.out.print("Masukkan panjang: ");
            int p = sc.nextInt();
            System.out.print("Masukkan lebar: ");
            int l = sc.nextInt();
            System.out.print("Masukkan tinggi: ");
            int t = sc.nextInt();

            System.out.println("Luas permukaan balok ke-" + i + " adalah " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume balok ke-" + i + " adalah " + hitungVolume(t, p, l));
        }

        sc.close();
    }
}
```


Hasil run:

![Gambar Output Percobaan 5](img/5.2.png)

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Program bangun ruang `TabungKerucut21` (Presensi Ganjil - No. 21) yang memuat fungsi `luasLingkaran`, `volumeTabung`, `luasPermukaanTabung`, dan `volumeKerucut` dengan menu perulangan
* [x] **Tugas 2:** Program pengelolaan bank sampah `BankSampah21` menggunakan fungsi `inputSetoran`, `tampilSetoran`, `totalSetoran`, `hitungSaldo`, dan `nasabahTerbanyak`
* [x] **Tugas 3:** Program rekap usaha laundry `RekapLaundry21` menggunakan array 2 dimensi dan 1 dimensi beserta fungsi-fungsi pengolahan dan statistik layanan/hari (versi statis 4×6 maupun dinamis sesuai input pengguna)



### 3.1 Implementasi Kode Tugas

#### Tugas 1 - TabungKerucut21 (Presensi Ganjil)

```java

import java.util.Scanner;

public class TabungKerucut21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        byte kode;
        do {
            System.out.println("=============================================");
            System.out.println("1. Perhitungan luas lingkaran\n2. Perhitungan volume tabung\n3. Perhitungan luas permukaan tabung\n4. Perhitungan Volume kerucut\n0. Keluar dari program");
            System.out.print("Masukkan kode menu pilihan: ");
            kode = sc.nextByte();
            System.out.println("---------------------------------------------");
            
            double r, t;
            switch (kode) {
                case 1 :
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();

                    System.out.printf("Luas lingkaran \t= %.2f\n", luasLingkaran(r));
                    System.out.println("---------------------------------------------");
                    break;

                case 2 : 
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Volume tabung \t= %.2f\n", volumeTabung(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 3 :
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Luas permukaan tabung \t= %.2f\n", luasPermukaanTabung(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 4:
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Volume kerucut \t= %.2f\n", volumeKerucut(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 0 :
                    System.out.println("Program berhenti");
                    System.out.println("=============================================");
                    break;

                default:
                    System.out.println("Input tidak valid");
                    System.out.println("---------------------------------------------");
            }
        } while (kode != 0);
        sc.close();
    }

    static double luasLingkaran (double r) {
        double luasLingkaran = 3.14 * r * r;
        return luasLingkaran;
    }

    static double volumeTabung(double r, double t) {
        double volT = luasLingkaran(r) * t;
        return volT;
    }

    static double luasPermukaanTabung (double r, double t) {
        double luasTabung = (2 * luasLingkaran(r)) + (2 * 3.14 * r * t);
        return luasTabung;
    }

    static double volumeKerucut (double r, double t) {
        double volK = volumeTabung(r, t) / (double)3;
        return volK;
    }

}


```

Hasil run:

![Gambar Output tugas 1](img/6.1.png)


#### Tugas 2 - BankSampah21

```java
import java.util.Scanner;

public class BankSampah21 {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("----- Input Jumlah Nasabah -----");
		System.out.print("Masukkan jumlah nasabah: ");
		int jumlahNasabah = sc.nextInt();
		
		double[] setoran = inputSetoran(jumlahNasabah);
		System.out.println("----- Rekap Berat Setoran Nasabah -----");
		tampilSetoran(setoran);
		System.out.println("Total setoran seluruh nasabah: " + totalSetoran(setoran) + " kg");
		System.out.println("----- Rekap Saldo Nasabah -----");
		for (int i = 0; i < setoran.length; i++) {
			double saldo = hitungSaldo(setoran[i], 3000);
			System.out.println("Saldo nasabah " + (i + 1) + ": Rp " + saldo);
		}
		System.out.println("Nasabah dengan setoran terbesar: Nasabah " + (nasabahTerbanyak(setoran) + 1));
	}
	
	static double[] inputSetoran(int n) {
		double[] beratSetoran = new double[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Masukkan berat setoran nasabah " + (i + 1) + "(kg): ");
			beratSetoran[i] = sc.nextDouble();
		}
		return beratSetoran;
	}
	
	static void tampilSetoran (double[] s) {
		for (int i = 0; i < s.length; i++) {
			System.out.println("Berat setoran nasabah " + (i + 1) + ": " + s[i] + " kg");
		}
	}
	
	static double totalSetoran (double[] s) {
		double total = 0;
		for (int i = 0; i < s.length; i++) {
			total += s[i];
		}
		return total;
	}
	
	static double hitungSaldo(double b, int h) {
		return b * h;
	}
	
	static int nasabahTerbanyak (double[] s) {
		double terbesar = s[0];
		int idxTerbesar = 0;
		for (int i = 1; i < s.length; i++) {
			if (s[i] > terbesar) {
				terbesar = s[i];
				idxTerbesar = i;
			}
		}
		return idxTerbesar;
	}
}


```

Hasil run:

![Gambar Output tugas 1](img/6.2.png)


#### Tugas 3 - RekapLaundry21

**Bagian A (Data Tetap 4 Layanan × 6 Hari)**

```java
public class RekapLaundry21 {
    public static void main (String[] args) {
        int[][] laundry = new int[4][];
		String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express "};
		int[] harga = {6000,8000,5000,12000};
		String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
		
        data(laundry); //input data laundry
        tampilkanData(laundry, layanan, harga, hari); //menampilkan data
		System.out.println("----- TOTAL BERAT PER LAYANAN -----");
        System.out.println("Total layanan cuci kering\t: " + totalPerLayanan(laundry, 0)); //Menghitung total layanan cuci kering
        System.out.println("Total layanan Cuci Setrika\t: " + totalPerLayanan(laundry, 1)); //Menghitung total layanan cuci setrika
        System.out.println("Total layanan Setrika Saja\t: " + totalPerLayanan(laundry,2)); //Menghitung total layanan setrika saja
        System.out.println("Total layanan Express\t\t: " + totalPerLayanan(laundry,3)); //Menghitung total layanan express
		System.out.println("----- LAYANAN DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
		tampilkanPalingBerat(laundry, layanan);
		System.out.println("----- HARI DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
		System.out.println("Hari tersibuk\t: " + hari[hariTersibuk(laundry)]);
		System.out.println("----- RINGKASAN PENDAPATAN -----");
		tampilkanPendapatan(laundry, layanan, harga);
	}

    static void data(int[][] x) {
        x[0] = new int[]{12, 15, 10, 18, 20, 25};
        x[1] = new int[]{20, 18, 22, 15, 30, 35};
        x[2] = new int[]{8, 5, 10, 7, 6, 12};
        x[3] = new int[]{3, 6, 2, 5, 8, 10};
    }

    static void tampilkanData(int[][] x, String[] l, int[] h, String[] hari) {
		System.out.print("Layanan\t\t\tHarga\t");
		for (int i = 0; i < hari.length; i++) {
			System.out.print(hari[i] + "\t");
		}
		System.out.println();
        for (int i = 0; i < x.length; i++) {
            System.out.print(l[i] + "\t\t");
            System.out.print(h[i] + "\t");
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }
	
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilkanPalingBerat(int[][] x, String[] l) {
		int palingBerat = -1;
		int layananTertinggi = 0;
		
        for (int i = 0; i < x.length; i++) {
			int total = 0;
			for (int j = 0; j < x[i].length; j++) {
				total += x[i][j];
			}
			if (total > palingBerat) {
				palingBerat = total;
				layananTertinggi = i;
			}
		}
		System.out.println("Layanan dengan total berat cucian tertinggi\t: " + l[layananTertinggi]);
		System.out.println("Berat layanan tertinggi\t\t\t\t: " + palingBerat);
    }
	
	static int hariTersibuk(int[][] data) {
		int palingBerat = -1;
		int hariTertinggi = 0;
		
		for (int i = 0; i < data[0].length; i++) {
			int total = 0;
			for (int j = 0; j < data.length; j++) {
				total += data[j][i];
			}
			if (total > palingBerat) {
				palingBerat = total;
				hariTertinggi = i;
			}
		}
		
		return hariTertinggi;
	}
	
	static void tampilkanPendapatan (int[][] x, String[] l, int[] h) {
		int pendapatan;
		int totalPendapatan = 0;
		
		for (int i = 0; i < x.length; i++) {
			pendapatan = 0;
			for (int j = 0; j < x[i].length; j++) {
				pendapatan += x[i][j] * h[i];
				totalPendapatan += x[i][j] * h[i];
			}
			System.out.println("Pendapatan " + l[i] + "\t: " + pendapatan);
		}
		System.out.println("Total seluruh pendapatan: " + totalPendapatan);
	}
}


```

**Bagian B (Modifikasi Input Dinamis)**

```java
import java.util.Scanner;

public class RekapLaundry21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] laundry = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        inputData(laundry, layanan, hari, sc);
        tampilkanData(laundry, layanan, harga, hari);

        System.out.println("----- TOTAL BERAT PER LAYANAN -----");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total layanan " + layanan[i] + "\t: " + totalPerLayanan(laundry, i) + " kg");
        }

        System.out.println("----- LAYANAN DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
        tampilkanPalingBerat(laundry, layanan);

        System.out.println("----- HARI DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
        System.out.println("Hari tersibuk\t: " + hari[hariTersibuk(laundry)]);

        System.out.println("----- RINGKASAN PENDAPATAN -----");
        tampilkanPendapatan(laundry, layanan, harga);

        sc.close();
    }

    static void inputData(int[][] x, String[] l, String[] hari, Scanner sc) {
        System.out.println("----- INPUT BERAT CUCIAN (KG) -----");
        for (int i = 0; i < x.length; i++) {
            System.out.println("Layanan: " + l[i]);
            for (int j = 0; j < x[i].length; j++) {
                System.out.print("  Berat hari " + hari[j] + " (kg): ");
                x[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilkanData(int[][] x, String[] l, int[] h, String[] hari) {
        System.out.print("\nLayanan\t\tHarga\t");
        for (int i = 0; i < hari.length; i++) {
            System.out.print(hari[i] + "\t");
        }
        System.out.println();
        for (int i = 0; i < x.length; i++) {
            System.out.print(l[i] + "\t\t" + h[i] + "\t");
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilkanPalingBerat(int[][] x, String[] l) {
        int palingBerat = -1;
        int layananTertinggi = 0;

        for (int i = 0; i < x.length; i++) {
            int total = totalPerLayanan(x, i);
            if (total > palingBerat) {
                palingBerat = total;
                layananTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat cucian tertinggi\t: " + l[layananTertinggi]);
        System.out.println("Berat layanan tertinggi\t\t\t\t: " + palingBerat + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int palingBerat = -1;
        int hariTertinggi = 0;

        for (int i = 0; i < data[0].length; i++) {
            int total = 0;
            for (int j = 0; j < data.length; j++) {
                total += data[j][i];
            }
            if (total > palingBerat) {
                palingBerat = total;
                hariTertinggi = i;
            }
        }
        return hariTertinggi;
    }

    static void tampilkanPendapatan(int[][] x, String[] l, int[] h) {
        int totalPendapatan = 0;

        for (int i = 0; i < x.length; i++) {
            int pendapatan = totalPerLayanan(x, i) * h[i];
            totalPendapatan += pendapatan;
            System.out.println("Pendapatan " + l[i] + "\t: Rp " + pendapatan);
        }
        System.out.println("Total seluruh pendapatan: Rp " + totalPendapatan);
    }
}
```

Hasil run:

![Gambar Output tugas 1](img/6.3.png)

![Gambar Output tugas 1](img/6.4.png)


---

## 4: KESIMPULAN

Dari praktikum Jobsheet 12 mengenai Fungsi 1, dapat disimpulkan bahwa:

1. **Fungsi `static`** memungkinkan pemisahan logika program menjadi bagian-bagian kecil yang dapat dipanggil langsung dari `main`, baik bertipe `void` (menjalankan aksi tanpa nilai kembalian) maupun bertipe data tertentu dengan `return` (mengembalikan hasil untuk diolah kembali).
2. **Parameter dan argumen** membuat fungsi bersifat dinamis; saat memanggil fungsi, jumlah, tipe data, dan urutan argumen harus sesuai dengan parameter, serta Java menerapkan *pass-by-value* sehingga perubahan nilai parameter di dalam fungsi tidak mengubah variabel asalnya di `main`.
3. **Parameter *varargs*** (`TipeData... nama`) mempermudah pengiriman jumlah argumen yang fleksibel (0 atau lebih) dan diperlakukan sebagai array di dalam fungsi, dengan aturan wajib berada di posisi paling akhir dan maksimal satu per fungsi.
4. **Pemrograman modular dengan fungsi** menghasilkan kode yang lebih ringkas, terstruktur, *reusable*, dan mudah diperbaiki dibandingkan penulisan langsung tanpa fungsi, termasuk untuk studi kasus nyata seperti kasir kafe, bangun ruang, bank sampah, dan rekap laundry.


