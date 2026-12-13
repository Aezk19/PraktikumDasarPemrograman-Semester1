# JOBSHEET 14 - FUNGSI REKURSIF

**Identitas Mahasiswa:**

* **Nama:** Muhammad Akbar

* **NIM:** 264107020029

* **Kelas / No. Presensi:** TI-1D/21

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa memahami konsep fungsi rekursif.

2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program.

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

Membuat project `Rekursif` dan file `Percobaan1.java` yang berisi fungsi `faktorialRekursif()` dan `faktorialIteratif()` untuk menghitung nilai faktorial suatu bilangan serta membandingkan kedua algoritma tersebut.

#### 2.1.1 Kode Program Java

```java
public class Percobaan1 {
    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor *= i;
        }
        return faktor;
    }
}


```

#### 2.1.2 Hasil Running / Screenshot Output

![Gambar Output percobaan 1](img/1.1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.

  * **Jawab:**
    * **Fungsi rekursif** adalah fungsi yang memanggil dirinya sendiri untuk memecah masalah menjadi sub-masalah yang lebih kecil hingga mencapai kondisi berhenti.
    * ***Base Case***: `if (n == 0) { return (1); }` — berfungsi sebagai kondisi berhenti agar pemanggilan rekursif tidak berjalan terus-menerus tanpa henti.
    * ***Recursion Call***: `return (n * faktorialRekursif(n - 1));` — berfungsi memanggil kembali fungsi `faktorialRekursif()` dengan argumen yang diperkecil (`n - 1`) agar bergerak menuju *base case*.

* **Pertanyaan 2:** Jalankan program dengan nilai $n = 0$, $1$, dan $5$. Bandingkan hasil dari fungsi `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.

  * **Jawab:**
    * **Perbandingan hasil:** Keduanya menghasilkan nilai yang **sama persis**, yaitu `1` untuk $n = 0$, `1` untuk $n = 1$, dan `120` untuk $n = 5$.
    * **Perbedaan alur eksekusi:** `faktorialRekursif()` memanggil dirinya sendiri berulang kali dari `n` turun ke `0` (tersimpan di *call stack*), lalu mengalikan hasilnya saat proses *return*. Sedangkan `faktorialIteratif()` menghitung langsung dalam satu fungsi menggunakan perulangan `for` dari `i = n` hingga `1` dan menyimpannya ke variabel `faktor`.

* **Pertanyaan 3:** Tanpa menjalankan program, jabarkan *trace* fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`. Kemudian jalankan program untuk memeriksa hasilnya.

  * **Jawab:**
    * **Fase Ekspansi:**
      * `faktorialRekursif(4)` → `4 * faktorialRekursif(3)`
      * `faktorialRekursif(3)` → `3 * faktorialRekursif(2)`
      * `faktorialRekursif(2)` → `2 * faktorialRekursif(1)`
      * `faktorialRekursif(1)` → `1 * faktorialRekursif(0)`
      * `faktorialRekursif(0)` → `return 1` (*Base Case*)
    * **Fase Substitusi:**
      * `faktorialRekursif(1)` → `1 * 1 = 1`
      * `faktorialRekursif(2)` → `2 * 1 = 2`
      * `faktorialRekursif(3)` → `3 * 2 = 6`
      * `faktorialRekursif(4)` → `4 * 6 = 24`
    * **Hasil akhir:** `24` (sesuai saat program dijalankan).

* **Pertanyaan 4:** Ubah *Recursion Call* dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan $n = 5$. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kode program tersebut.

  * **Jawab:** Terjadi `StackOverflowError` karena nilai `n` terus bertambah (`5 → 6 → 7 → ...`) sehingga menjauhi dan **tidak pernah mencapai *base case* (`n == 0`)**. Akibatnya pemanggilan fungsi berlangsung terus-menerus hingga memori *call stack* penuh. Perbaikannya adalah mengembalikan *recursion call* menjadi `return (n * faktorialRekursif(n - 1));`.

---

### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

Membuat file `Percobaan2.java` dengan fungsi rekursif `hitungPangkat(int x, int y)` untuk menghitung hasil perpangkatan suatu bilangan berdasarkan input dari keyboard menggunakan `Scanner`.

#### 2.2.1 Kode Program Java

```java
import java.util.Scanner;

public class Percobaan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.print("Rekursif : ");
        int hasilRekursif = hitungPangkat(bilangan, pangkat);
        System.out.println(" = " + hasilRekursif);

        System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
        sc.close();
    }

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }
}


```

#### 2.2.2 Hasil Running / Screenshot Output

![Gambar Output percobaan 2](img/2.1.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Pada `Percobaan2`, jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi tersebut.

  * **Jawab:** Pemanggilan rekursif `hitungPangkat()` berhenti saat nilai pangkat `y == 0`.
    * ***Base Case***: `if (y == 0) { ... return (1); }`
    * ***Recursion Call***: `return (x * hitungPangkat(x, y - 1));`

* **Pertanyaan 2:** Prediksi hasil pemanggilan `hitungPangkat(5, 0)` dan `hitungPangkat(0, 5)`, kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.

  * **Jawab:**
    * **`hitungPangkat(5, 0)` menghasilkan `1`**: Karena `y == 0`, fungsi langsung masuk ke *base case* dan mengembalikan `1` ($5^0 = 1$).
    * **`hitungPangkat(0, 5)` menghasilkan `0`**: Fungsi melakukan rekursi 5 kali (`0 * 0 * 0 * 0 * 0 * 1`), sehingga hasil akhirnya `0` ($0^5 = 0$).

* **Pertanyaan 3:** Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: `hitungPangkat(2, 5)` dicetak $2 \times 2 \times 2 \times 2 \times 2 \times 1 = 32$.

  * **Jawab:**

    ```java
    import java.util.Scanner;

    public class Percobaan2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int bilangan, pangkat;

            System.out.print("Bilangan yang dihitung: ");
            bilangan = sc.nextInt();
            System.out.print("Pangkat: ");
            pangkat = sc.nextInt();

            int hasil = hitungPangkat(bilangan, pangkat);
            System.out.println(" = " + hasil);
            sc.close();
        }

        static int hitungPangkat(int x, int y) {
            if (y == 0) {
                System.out.print("1");
                return (1);
            } else {
                System.out.print(x + "x");
                return (x * hitungPangkat(x, y - 1));
            }
        }
    }
    ```

* **Pertanyaan 4:** Buatlah fungsi `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.

  * **Jawab:** Saat diuji dengan input yang sama (misalnya bilangan `2` dan pangkat `5`), `hitungPangkat()` (rekursif) dan `hitungPangkatIteratif()` (iteratif) menghasilkan nilai yang **sama persis**, yaitu `32`.

    ```java
    import java.util.Scanner;

    public class Percobaan2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int bilangan, pangkat;

            System.out.print("Bilangan yang dihitung: ");
            bilangan = sc.nextInt();
            System.out.print("Pangkat: ");
            pangkat = sc.nextInt();

            System.out.print("Rekursif : ");
            int hasilRekursif = hitungPangkat(bilangan, pangkat);
            System.out.println(" = " + hasilRekursif);

            System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
            sc.close();
        }

        static int hitungPangkat(int x, int y) {
            if (y == 0) {
                System.out.print("1");
                return (1);
            } else {
                System.out.print(x + "x");
                return (x * hitungPangkat(x, y - 1));
            }
        }

        static int hitungPangkatIteratif(int x, int y) {
            int hasil = 1;
            for (int i = 1; i <= y; i++) {
                hasil *= x;
            }
            return hasil;
        }
    }
    ```

---

### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

Membuat file `Percobaan3.java` dengan fungsi rekursif `hitungLaba(double saldo, int tahun)` untuk menghitung jumlah saldo investasi setelah mendapatkan laba 11% per tahun selama beberapa tahun.

#### 2.3.1 Kode Program Java

```java
import java.util.Scanner;

public class Percobaan3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldoAwal, persenLaba;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba per tahun (%): ");
        persenLaba = sc.nextDouble();
        System.out.print("Lama investasi (tahun): ");
        tahun = sc.nextInt();

        System.out.printf("Jumlah saldo setelah %d tahun : %.2f\n", tahun, hitungLaba(saldoAwal, tahun, persenLaba));
        sc.close();
    }

    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persenLaba / 100.0) * hitungLaba(saldo, tahun - 1, persenLaba));
        }
    }
}


```

#### 2.3.2 Hasil Running / Screenshot Output

![Gambar Output percobaan 3](img/3.1.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Pada `Percobaan3`, tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `hitungLaba()` serta jelaskan kegunaan masing-masing.

  * **Jawab:**
    * ***Base Case***: `if (tahun == 0) { return (saldo); }` — menghentikan rekursi ketika lama investasi mencapai `0` tahun dengan mengembalikan nilai `saldo` awal.
    * ***Recursion Call***: `return (1.11 * hitungLaba(saldo, tahun - 1));` (atau `return ((1 + persenLaba / 100.0) * hitungLaba(saldo, tahun - 1, persenLaba));`) — memanggil kembali `hitungLaba()` untuk tahun sebelumnya (`tahun - 1`) lalu mengalikannya dengan faktor pertumbuhan laba tiap tahun.

* **Pertanyaan 2:** Jabarkan *trace* fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000, 3)`, kemudian jalankan program untuk memeriksa hasilnya.

  * **Jawab:**
    * **Fase Ekspansi:**
      * `hitungLaba(100000, 3)` → `1.11 * hitungLaba(100000, 2)`
      * `hitungLaba(100000, 2)` → `1.11 * hitungLaba(100000, 1)`
      * `hitungLaba(100000, 1)` → `1.11 * hitungLaba(100000, 0)`
      * `hitungLaba(100000, 0)` → `return 100000` (*Base Case*)
    * **Fase Substitusi:**
      * `hitungLaba(100000, 1)` → `1.11 * 100000 = 111000.0`
      * `hitungLaba(100000, 2)` → `1.11 * 111000.0 = 123210.0`
      * `hitungLaba(100000, 3)` → `1.11 * 123210.0 = 136763.1`
    * **Hasil akhir:** `136763.1` (Rp136.763,10).

* **Pertanyaan 3:** Prediksi hasil pemanggilan `hitungLaba(100000, 0)` dan `hitungLaba(100000, 1)`, kemudian buktikan dengan menjalankan program.

  * **Jawab:**
    * **`hitungLaba(100000, 0)` menghasilkan `100000.0`**: Langsung masuk *base case* (`tahun == 0`), sehingga saldo belum bertambah laba.
    * **`hitungLaba(100000, 1)` menghasilkan `111000.0`**: Rekursi berjalan 1 kali (`1.11 * 100000.0`), yaitu saldo awal ditambah laba 11% selama 1 tahun.

* **Pertanyaan 4:** Modifikasi fungsi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 3 tahun. Bandingkan hasilnya.

  * **Jawab:**
    * **Hasil perbandingan (saldo awal Rp100.000, lama 3 tahun):**
      * Laba **5%**: saldo akhir **Rp115.762,50** (laba Rp15.762,50).
      * Laba **10%**: saldo akhir **Rp133.100,00** (laba Rp33.100,00).
      * Selisih saldo akhirnya adalah **Rp17.337,50**; karena bunga bersifat majemuk (*compounding*), kenaikan persentase laba menjadi 2 kali lipat menghasilkan keuntungan lebih dari 2 kali lipat.

    ```java
    import java.util.Scanner;

    public class Percobaan3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            double saldoAwal, persenLaba;
            int tahun;

            System.out.print("Jumlah saldo awal: ");
            saldoAwal = sc.nextDouble();
            System.out.print("Persentase laba per tahun (%): ");
            persenLaba = sc.nextDouble();
            System.out.print("Lama investasi (tahun): ");
            tahun = sc.nextInt();

            System.out.printf("Jumlah saldo setelah %d tahun : %.2f\n", tahun, hitungLaba(saldoAwal, tahun, persenLaba));
            sc.close();
        }

        static double hitungLaba(double saldo, int tahun, double persenLaba) {
            if (tahun == 0) {
                return (saldo);
            } else {
                return ((1 + persenLaba / 100.0) * hitungLaba(saldo, tahun - 1, persenLaba));
            }
        }
    }
    ```

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Program fungsi rekursif dan iteratif untuk menghitung dan mencetak total $N$ bilangan sesuai nomor absen (absen ganjil: penjumlahan $N$ bilangan ganjil pertama; absen genap: penjumlahan $N$ bilangan genap pertama) serta membandingkan hasilnya.

* [x] **Tugas 2:** Program fungsi rekursif untuk menghitung harga akhir barang dengan diskon bertingkat sebesar 10% pada setiap tahap, serta menampilkan harga barang pada setiap tahapan diskon beserta harga akhirnya.

### 3.1 Implementasi Kode Tugas

#### Tugas 1 - Penjumlahan $N$ Bilangan Ganjil Pertama (Rekursif & Iteratif)

```java
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("\nRekursif:");
        System.out.println(penjumlahanRekursif(n) + " = " + hitungPenjumlahanRekursif(n));

        System.out.println("\nIteratif:");
        int hasilIteratif = hitungPenjumlahanIteratif(n);
        System.out.println(" = " + hasilIteratif);

        sc.close();
    }

    static String penjumlahanRekursif(int n) {
        if (n <= 0) {
            return "0";
        } else if (n == 1) {
            return "1";
        } else {
            return penjumlahanRekursif(n - 1) + " + " + (n * 2 - 1);
        }
    }

    static int hitungPenjumlahanRekursif(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return hitungPenjumlahanRekursif(n - 1) + (n * 2 - 1);
        }
    }

    static int hitungPenjumlahanIteratif(int n) {
        if (n <= 0) {
            System.out.print("0");
            return 0;
        }
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            int ganjil = i * 2 - 1;
            jumlah += ganjil;
            if (i == 1) {
                System.out.print(ganjil);
            } else {
                System.out.print(" + " + ganjil);
            }
        }
        return jumlah;
    }
}


```

Hasil run:

![Gambar Output tugas 1](img/4.1.png)

#### Tugas 2 - Perhitungan Diskon Bertingkat 10% (Rekursif)

```java
import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahapan = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskonBertingkat(hargaAwal, tahapan);
        System.out.printf("\nHarga akhir: Rp%.2f\n", hargaAkhir);

        sc.close();
    }

    static double hitungDiskonBertingkat(double harga, int tahap) {
        if (tahap == 0) {
            return harga;
        } else {
            double hargaSebelumnya = hitungDiskonBertingkat(harga, tahap - 1);
            double hargaSetelahDiskon = hargaSebelumnya * 0.9;
            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f\n", tahap, hargaSetelahDiskon);
            return hargaSetelahDiskon;
        }
    }
}
 

```

Hasil run:

![Gambar Output tugas 2](img/5.1.png)

---

## 4: KESIMPULAN

Dari praktikum Jobsheet 14 mengenai Fungsi Rekursif, dapat disimpulkan bahwa:

1. **Fungsi rekursif** adalah fungsi yang memanggil dirinya sendiri dengan dua komponen utama, yaitu ***Base Case*** (kondisi berhenti agar terhindar dari `StackOverflowError`) dan ***Recursion Call*** (pemanggilan ulang yang memperkecil masalah menuju *base case*).
2. **Alur kerja rekursi** berjalan melalui **fase ekspansi** (pemanggilan berulang hingga mencapai *base case*) dan **fase substitusi** (pengembalian serta perhitungan hasil dari *base case* kembali ke pemanggil awal).
3. **Rekursif dan iteratif** memberikan hasil perhitungan yang sama (seperti pada faktorial, perpangkatan, dan penjumlahan bilangan ganjil); rekursif lebih ringkas untuk pola perhitungan berulang secara matematis, sedangkan iteratif memanfaatkan perulangan tanpa tumpukan *call stack*.
4. **Penerapan pada studi kasus nyata** seperti perhitungan saldo investasi berbunga majemuk dan diskon bertingkat 10% menunjukkan bahwa fungsi rekursif sangat cocok untuk proses yang nilainya bergantung pada hasil tahap sebelumnya.
