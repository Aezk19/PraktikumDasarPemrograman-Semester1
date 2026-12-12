# JOBSHEET 9 - ARRAY 1 DIMENSI

**Identitas Mahasiswa:**
  * **Nama:** Muhammad Akbar
  * **NIM:** 264107020029
* **Kelas / No. Presensi:** TI-1D/21

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi, dan mengakses elemennya dalam bahasa pemrograman Java.
2. Mahasiswa mampu membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan mengolah data, termasuk menggunakan perulangan `for` dan `foreach`.
3. Mahasiswa mampu menerapkan operasi aritmatika pada elemen array, seperti menghitung total, rata-rata, nilai tertinggi, dan nilai terendah.
4. Mahasiswa mampu menerapkan algoritma pencarian (*searching*) dan pengurutan (*sorting*) sederhana pada array 1 dimensi.
5. Mahasiswa mampu menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan dengan kehidupan kampus dan sehari-hari.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

Membuat program sederhana untuk mendeklarasikan array bertipe integer (`bil`) berkapasitas 4 elemen, mengisi nilai ke masing-masing indeks, serta menampilkannya menggunakan perulangan `for`, `foreach`, dan method `Arrays.toString()`.

#### 2.1.1 Kode Program Java
```java
import java.util.Arrays;

public class ArrayBilangan21 {
    public static void main(String[] args) {
        int[] bil = new int[4];

        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }

        for (int nilai : bil) {
            System.out.println(nilai);
        }

        System.out.println(Arrays.toString(bil));


    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output
![Gambar Output Percobaan 1](img/1.1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jika isi masing-masing elemen array `bil` diubah dengan angka `5.0`, `12867`, `7.5`, `2000000`, apa yang terjadi? Mengapa bisa demikian?


  * **Jawab:** Yang terjadi adalah error, hal tersebut bisa terjadi karena variabel bil diinisialisasi dengan tipe data integer array sehingga hanya dapat menyimpan nilai/elemen dengan tipe integer/bulat, oleh karena itulah ketika elemen array bil diubah dengan angka desimal akan terjadi error


* **Pertanyaan 2:** Modifikasi kode program di atas dengan melakukan inisialisasi elemen array sekaligus pada saat deklarasi array (tanpa `new int[4]` dan pengisian satu per satu).


  * **Jawab:** 

      ```java
      import java.util.Arrays;

      public class ArrayBilangan21 {
          public static void main(String[] args) {
              int[] bil = {5, 13, -7, 17};

              for (int i = 0; i < bil.length; i++) {
                  System.out.println("bil[" + i + "] = " + bil[i]);
              }

              for (int nilai : bil) {
                  System.out.println(nilai);
              }

              System.out.println(Arrays.toString(bil));


          }
      }
      ```


* **Pertanyaan 3:** Ubah statement penampilan pada langkah ke-4 menjadi seperti berikut: `System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));` Apa keluaran dari program? Jelaskan maksud dari statement tersebut.


  * **Jawab:** 
    *  Keluarannya adalah : 
     
      ![Gambar Output Percobaan 1](img/1.2.png)
  Statement tersebut memiliki maksud menambahkan output print berupa double = bilangan elemen pada array ke i dikalikan dengan dua

* **Pertanyaan 4:** Jika kondisi pada statement for-loop di atas diubah menjadi `i <= 4`, apa keluaran dari program? Mengapa demikian?


  * **Jawab:** Akan muncul error out of bounds karena pada perulangan tersebut program ingin memanggil array bil index ke 4, sedangkan array bil hanya memiliki index hingga 3


* **Pertanyaan 5:** Apa perbedaan antara menampilkan array menggunakan `for` loop, `foreach` loop, dan `Arrays.toString()` pada langkah ke-5? Kapan sebaiknya masing-masing digunakan?


  * **Jawab:** 
    * `for` loop : output bebas diatur manual, bisa merubah elemen array.  
Digunakan saat membutuhkan nomor indeks, ingin menggunakan array secara terbalik, hanya menampilkan beberapa elemen, atau ingin merubah nilai di dalam array.
    * `foreach` loop : tidak bisa merubah elemen array, sintaks lebih ringkas
Digunakan saat ingin membaca dan menampilkan semua elemen secara berurutan dari awal sampai akhir tanpa peduli indeksnya.
    *  `Arrays.toString()` : format output otomatis, tidak bisa merubah isi array, memanggilnya cukup 1 baris kode
Digunakan saat hanya ingin mengecek isi array untuk debugging



---

### 2.2 Percobaan 2: Studi Kasus SIAKAD - Input Nilai Mahasiswa dan Status Kelulusan

Pada Sistem Informasi Akademik (SIAKAD), dosen perlu menginput nilai akhir 10 mahasiswa ke dalam array `nilaiAkhir` dan mengetahui status kelulusan masing-masing mahasiswa secara cepat (`LULUS` apabila nilai lebih dari 70, `TIDAK LULUS` apabila sebaliknya).

#### 2.2.1 Kode Program Java

```java
import java.util.Scanner;

public class ArrayNilai21 {
    public static void main(String[] args) {
        int[] nilaiAkhir = new int[10];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = sc.nextInt();
        }

        for (int i = 0; i < nilaiAkhir.length; i++) {
            String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
        }
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output
![Gambar Output Percobaan 2](img/2.1.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa yang dimaksud dengan kondisi `i < nilaiAkhir.length` pada perulangan di atas?


  * **Jawab:** Yang dimaksud adalah perulangan berjalan jika kondisi i kurang dari panjang array nilaiAkhir terpenuhi


* **Pertanyaan 2:** Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus saja (`nilai > 70`), tanpa menampilkan yang tidak lulus. Jelaskan alur programnya!


  * **Jawab:** 


    ```java
        import java.util.Scanner;
    
    public class ArrayNilai21 {
        public static void main(String[] args) {
            int[] nilaiAkhir = new int[10];
            Scanner sc = new Scanner(System.in);
    
            for (int i = 0; i < nilaiAkhir.length; i++) {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                nilaiAkhir[i] = sc.nextInt();
            }
    
            for (int i = 0; i < nilaiAkhir.length; i++) {
                if (nilaiAkhir[i] > 70) {
                    System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (LULUS)");
                } 
            }
        }
    }
    
    ```
    Alur programnya: 1. input nilai mahasiswa ke i, setelah itu tiap elemen array akan dicek apakah nilai akhirnya lebih dari 70. jika iya maka akan diprint mahasiswa ke i (LULUS) dan jika tidak lebih dari 70 maka tidak akan ada output apa-apa

* **Pertanyaan 3:** Ubah perulangan pada langkah ke-4 dan ke-5 dari `for` loop menjadi `foreach` loop. Apakah seluruh bagian program dapat diubah menjadi `foreach`? Jelaskan bagian mana yang bisa dan tidak bisa, beserta alasannya.


    * **Jawab:** Tidak seluruh bagian bisa diubah menjadi foreach.
        * Langkah ke-4 (input nilai) — Tidak bisa: foreach hanya membaca salinan nilai elemen array sehingga tidak bisa dipakai untuk mengisi atau mengubah isi array (nilaiAkhir[i] = sc.nextInt()), dan tidak memiliki indeks.
        * Langkah ke-5 (menampilkan hasil) — Bisa: Karena hanya membaca isi array. Namun karena foreach tidak punya nomor indeks, perlu variabel bantu (misalnya no) jika tetap ingin menampilkan nomor urut mahasiswa.

        ```java
        import java.util.Scanner;

        public class ArrayNilai21 {
            public static void main(String[] args) {
                int[] nilaiAkhir = new int[10];
                Scanner sc = new Scanner(System.in);

                for (int i = 0; i < nilaiAkhir.length; i++) {
                    System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                    nilaiAkhir[i] = sc.nextInt();
                }

                int no = 1;
                for (int nilai : nilaiAkhir) {
                    String status = (nilai > 70) ? "LULUS" : "TIDAK LULUS";
                    System.out.println("Mahasiswa ke-" + no + ": " + nilai + " (" + status + ")");
                    no++;
                }
            }
        }
        ```


* **Pertanyaan 4:** Modifikasi program agar turut menghitung dan menampilkan jumlah mahasiswa yang lulus dan jumlah mahasiswa yang tidak lulus di akhir program.


    * **Jawab:**


    ```java
    import java.util.Scanner;

    public class ArrayNilai21 {
        public static void main(String[] args) {
            int[] nilaiAkhir = new int[10];
            Scanner sc = new Scanner(System.in);

            for (int i = 0; i < nilaiAkhir.length; i++) {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                nilaiAkhir[i] = sc.nextInt();
            }

            for (int i = 0; i < nilaiAkhir.length; i++) {
                String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
                System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
            }

            int lulus = 0, tidakLulus = 0;
            for (int i = 0; i < nilaiAkhir.length; i++) {
                if (nilaiAkhir[i] > 70) {
                    lulus++;
                } else {
                    tidakLulus ++;
                }
            }
            System.out.println("Jumlah mahasiswa lulus: " + lulus);
            System.out.println("Jumlah mahasiswa tidak lulus: " + tidakLulus);
        }
    }
    ```


Hasil run:

![Gambar Output Percobaan 2](img/2.2.png)

---

### 2.3 Percobaan 3: Operasi Aritmatika pada Array - Total, Rata-rata, Nilai Tertinggi dan Terendah

Melanjutkan studi kasus SIAKAD untuk menghasilkan ringkasan rekap nilai akhir semester yang mencakup total nilai, rata-rata kelas, nilai tertinggi, nilai terendah, serta predikat kelas (`>= 85` "SANGAT BAIK", `>= 70` "BAIK", selebihnya "PERLU PENDAMPINGAN").

#### 2.3.1 Kode Program Java

```java
import java.util.Scanner;

public class ArrayPengelolaNilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt(); 
        double[] nilai = new double [jumlahMahasiswa];

        double total= 0;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            do {
                System.out.print("Masukkan nilai mahasiswa ke-"+ (i + 1) +" (0-100): ");
                nilai[i] = sc.nextDouble();
                if (nilai[i] < 0 || nilai[i] > 100) {
                    System.out.println("Input nilai tidak valid, input ulang");
                }
            } while (nilai[i] < 0 || nilai[i] > 100);
            total += nilai[i];
        }
        System.out.println("Total nilai: " + total);
        
        double rata2 = total/jumlahMahasiswa;

        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("Nilai mahasiswa ke-" + (i+1) + ": " + nilai[i]);
        }

        System.out.println("Rata-rata kelas: " + rata2);

        double tertinggi = nilai[0];
        double terendah = nilai[0];
        for (int i = 1; i < jumlahMahasiswa; i++) {
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            } 
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        String predikat;
        if (rata2 >= 85) {
            predikat = "SANGAT BAIK";
        } else if (rata2 >= 70) {
            predikat = "BAIK";
        } else {
            predikat = "PERLU PENDAMPINGAN";
        }

        System.out.println("Predikat kelas: " + predikat);
    }
}

```

#### 2.3.2 Hasil Running / Screenshot Output
![Gambar Output Percobaan 3](img/3.1.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Modifikasi kode program di atas agar dapat menampilkan banyaknya mahasiswa yang lulus, yaitu mahasiswa yang memiliki nilai lebih besar dari 70 (`> 70`).


* **Jawab:**


    ```java
    import java.util.Scanner;

    public class ArrayRataNilai21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int[] nilaiMhs = new int[10];
            int total = 0;
            double rata2;

            int lulus = 0;
            for (int i = 0; i < nilaiMhs.length; i++) {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                nilaiMhs[i] = sc.nextInt();
                if (nilaiMhs[i] > 70) lulus++;
                total += nilaiMhs[i];
            }

            rata2 = (double) total / nilaiMhs.length;
            System.out.println("Total nilai: " + total);
            System.out.println("Rata-rata: " + rata2);

            int tertinggi = nilaiMhs[0];
            int terendah = nilaiMhs[0];
            for (int i = 1; i < nilaiMhs.length; i++) {
                if (nilaiMhs[i] > tertinggi) tertinggi = nilaiMhs[i];
                if (nilaiMhs[i] < terendah) terendah = nilaiMhs[i];
            }
            System.out.println("Nilai tertinggi: " + tertinggi);
            System.out.println("Nilai terendah: " + terendah);
            System.out.println("Jumlah mahasiswa lulus: " + lulus);

        }
    }


    ```


* **Pertanyaan 2:** Modifikasi program di atas sehingga program menerima jumlah elemen array berdasarkan input dari pengguna (tidak selalu 10), lalu tetap dapat menghitung total, rata-rata, nilai tertinggi, dan nilai terendah dengan benar.


* **Jawab:**


    ```java
    import java.util.Scanner;

    public class ArrayRataNilai21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Masukkan jumlah mahasiswa: ");
            int n = sc.nextInt();
            int[] nilaiMhs = new int[n];
            int total = 0;
            double rata2;

            int lulus = 0;
            for (int i = 0; i < nilaiMhs.length; i++) {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                nilaiMhs[i] = sc.nextInt();
                if (nilaiMhs[i] > 70) lulus++;
                total += nilaiMhs[i];
            }

            rata2 = (double) total / nilaiMhs.length;
            System.out.println("Total nilai: " + total);
            System.out.println("Rata-rata: " + rata2);

            int tertinggi = nilaiMhs[0];
            int terendah = nilaiMhs[0];
            for (int i = 1; i < nilaiMhs.length; i++) {
                if (nilaiMhs[i] > tertinggi) tertinggi = nilaiMhs[i];
                if (nilaiMhs[i] < terendah) terendah = nilaiMhs[i];
            }
            System.out.println("Nilai tertinggi: " + tertinggi);
            System.out.println("Nilai terendah: " + terendah);
            System.out.println("Jumlah mahasiswa lulus: " + lulus);

        }
    }


    ```


* **Pertanyaan 3:** Mengapa pada perhitungan rata-rata digunakan `(double) total / nilaiMhs.length`, bukan langsung `total / nilaiMhs.length`? Jelaskan!


* **Jawab:** Karena total dan nilaiMhs.length sama-sama bertipe int (bilangan bulat). Jika langsung dibagi (total / nilaiMhs.length), Java akan melakukan pembagian bilangan bulat sehingga angka di belakang koma terpotong (contoh: 15 / 2 menghasilkan 7, bukan 7.5). Dengan (double) (type casting), total diubah menjadi bilangan desimal terlebih dahulu agar hasil rata-ratanya akurat.



---

### 2.4 Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

Menerapkan algoritma pencarian linear (*Linear Search*) untuk menemukan indeks suatu nilai pada array, serta algoritma pengurutan (*Bubble Sort*) untuk mengurutkan isi array dari terkecil ke terbesar.

#### 2.4.1 Kode Program Java

**Bagian A - Linear Search**

```java
public class SearchNilai21 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55 , 88, 72};
        int key = 90;
        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }
    }
}
```

**Bagian B - Bubble Sort**

```java
import java.util.Arrays;

public class SortNilai21 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                if (nilai[j] > nilai[j + 1]) {
                int temp = nilai[j];
                nilai[j] = nilai[j + 1];
                nilai[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nilai));
    }
}
```

#### 2.4.2 Hasil Running / Screenshot Output

**Output Bagian A (Linear Search):**

![Gambar Output Percobaan 4](img/4.1.png)


**Output Bagian B (Bubble Sort):**

![Gambar Output Percobaan 4](img/4.2.png)


#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jelaskan maksud dari statement `break;` pada kode program Bagian A di atas!


    * **Jawab:** Statement break; berfungsi untuk langsung menghentikan perulangan for begitu nilai key yang dicari sudah ditemukan. Tujuannya agar program lebih efisien karena tidak perlu lagi memeriksa sisa elemen array berikutnya.


* **Pertanyaan 2:** Modifikasi kode program Bagian A sehingga program dapat menerima input berupa banyaknya elemen array nilai, isi array, dan sebuah nilai (`key`) yang ingin dicari dari pengguna, lalu mencetak indeks posisi elemen dari nilai (`key`) tersebut.


    * **Jawab:**


    ```java

    import java.util.Scanner;

    public class SearchNilai21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Berapa banyak elemen array: ");
            int panjangArray = sc.nextInt();
            
            int[] nilai = new int[panjangArray];
            for (int i = 0; i < panjangArray; i++) {
                System.out.print("Masukkan isi array ke-" + i + ": ");
                nilai[i] = sc.nextInt();
            }
            System.out.print("Masukkan key/nilai yang ingin dicari: ");
            int key = sc.nextInt();
            boolean ditemukan = false;

            for (int i = 0; i < nilai.length; i++) {
                if (nilai[i] == key) {
                    System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                    ditemukan = true;
                    break;
                }
            }
            if (!ditemukan) {
                System.out.println("Nilai " + key + " tidak ditemukan.");
            }
        }
    }


    ```


* **Pertanyaan 3:** Modifikasi program Bagian A agar menampilkan pesan "Nilai yang dicari tidak ditemukan" dengan format pesan yang lebih informatif apabila nilai yang dicari (`key`) tidak ada di dalam array.


    * **Jawab:**


    ```java

    import java.util.Scanner;

    public class SearchNilai21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Berapa banyak elemen array: ");
            int panjangArray = sc.nextInt();
            
            int[] nilai = new int[panjangArray];
            for (int i = 0; i < panjangArray; i++) {
                System.out.print("Masukkan isi array ke-" + i + ": ");
                nilai[i] = sc.nextInt();
            }
            System.out.print("Masukkan key/nilai yang ingin dicari: ");
            int key = sc.nextInt();
            boolean ditemukan = false;

            for (int i = 0; i < nilai.length; i++) {
                if (nilai[i] == key) {
                    System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                    ditemukan = true;
                    break;
                }
            }
            if (!ditemukan) {
                System.out.println("Nilai " + key + " tidak ditemukan di dalam array.");
            }
        }
    }


    ```


* **Pertanyaan 4:** Jelaskan langkah demi langkah cara kerja algoritma bubble sort pada Bagian B menggunakan data ujicoba yang tersedia!


    * **Jawab:** Data awal: [78, 65, 90, 55, 88, 72]. Bubble sort bekerja dengan membandingkan dua elemen yang bersebelahan; jika yang kiri lebih besar dari yang kanan, posisinya ditukar. Di setiap akhir iterasi, angka terbesar akan terdorong ke posisi belakang.
    * Iterasi 1 (i = 0):
        * 78 vs 65 → tukar → [65, 78, 90, 55, 88, 72]
        * 78 vs 90 → tetap
        * 90 vs 55 → tukar → [65, 78, 55, 90, 88, 72]
        * 90 vs 88 → tukar → [65, 78, 55, 88, 90, 72]
        * 90 vs 72 → tukar → [65, 78, 55, 88, 72, 90] (angka 90 sudah di posisi akhir)
    * Iterasi 2 (i = 1): 78 ditukar dengan 55, lalu 88 ditukar dengan 72 → [65, 55, 78, 72, 88, 90] (angka 88 sudah di posisi akhir)
    * Iterasi 3 (i = 2): 65 ditukar dengan 55, lalu 78 ditukar dengan 72 → [55, 65, 72, 78, 88, 90] (angka 78 sudah di posisi akhir)
    * Iterasi 4 (i = 3) & Iterasi 5 (i = 4): pengecekan elemen tersisa (55, 65, 72) tidak memicu pertukaran karena semuanya sudah urut.
    * Hasil akhir: [55, 65, 72, 78, 88, 90].


* **Pertanyaan 5:** Modifikasi program Bagian B agar mengurutkan array dari nilai terbesar ke terkecil (*descending*), bukan dari terkecil ke terbesar.


* **Jawab:**


```java
import java.util.Arrays;

public class SortNilai21 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                if (nilai[j] < nilai[j + 1]) {
                int temp = nilai[j];
                nilai[j] = nilai[j + 1];
                nilai[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nilai));
    }
}


```


Hasil run:
![Gambar Output Percobaan 4](img/4.3.png)

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Program pengelolaan nilai mahasiswa (input jumlah & nilai, hitung rata-rata, nilai tertinggi & terendah, serta tampilkan daftar nilai & status kelulusan)


* [x] **Tugas 2:** Program aplikasi pemesanan kafe kampus (fitur pencarian menu dengan *linear search*, pencatatan pesanan ke array terpisah, dan kalkulasi total biaya)



### 3.1 Implementasi Kode Tugas

#### Tugas 1 - Pengelolaan Nilai Mahasiswa

```java

import java.util.Scanner;

public class PengelolaNilaiMhs {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Masukkan jumlah matkul yang akan dinilai: ");
        int jumlahMatkul = sc.nextInt();
        int nilai[] = new int[jumlahMatkul]; 

        int total = 0;
        for (int i = 0; i < jumlahMatkul; i++) {
            do {
                System.out.print("Masukkan nilai (0-100) matkul-" + (i + 1) + ": " );
                nilai[i] = sc.nextInt();
                if (nilai[i] < 0 || nilai[i] > 100) {
                    System.out.println("Input nilai tidak valid, ulangi");
                } else {
                    total += nilai[i];
                }
            } while (nilai[i] < 0 || nilai[i] > 100);
        }

        System.out.println("Total nilai mahasiswa: " + total + ", dari " + jumlahMatkul + " matkul");

        double rata2 = (double)total / jumlahMatkul;
        System.out.println("Rata-rata seluruh nilai: " + rata2);

        int tertinggi = nilai[0];
        int terendah = nilai [0];
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] > tertinggi) tertinggi = nilai[i];
            if (nilai[i] < terendah) terendah = nilai[i];
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        String status[] = new String[jumlahMatkul];
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] > 70) status[i] = "LULUS"; 
            else status[i] = "TIDAK LULUS";
        }

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai matkul ke-" + (i + 1) + ": " + nilai[i] + "\t| Status:" + status[i]);
        }
    }
}

```

Hasil run:

![Gambar Output Tugas 1](img/t.1.png)

#### Tugas 2 - Aplikasi Pemesanan Kafe Kampus

DENGAN FITUR MENU
```java

import java.util.Arrays;
import java.util.Scanner;

public class PemesananCafe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Inisialisasi Array
        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000}; 
        String[] menuPesan;
        int[] hargaPesan;
        int[] jumlahPesan;
        boolean keluar = false;

        //Input kode fitur
        do {
            System.out.println("========== Daftar Fitur ==========");
            System.out.println("1. Pencarian Menu\n2. Pemesanan\n0. Keluar");
            System.out.print("Masukkan kode fitur: ");
            byte kode = sc.nextByte();
            sc.nextLine();

            //Blok switch case
            String konfirmasi;
            switch (kode) {
                case 1: // pencarian menu
                        System.out.println("============ Pencarian harga menu =============");
                        do {
                            System.out.print("Masukkan nama menu " + Arrays.toString(menu) + ": ");
                            String cariMenu = sc.nextLine();
                            //Pengulangan pencarian
                            boolean sesuai = false;
                            for (int i = 0; i < menu.length; i++) {
                                if (menu[i].equalsIgnoreCase(cariMenu)) {
                                    System.out.println(menu[i] + ": " + harga[i]);
                                    sesuai = true;
                                    break;
                                }
                            }
                            if (!sesuai) {
                                System.out.println("Menu tidak ada");
                            }

                            //Validasi apakah ingin mencari lagi
                            System.out.print("Apakah ingin mencari lagi (Y/T): ");
                            konfirmasi = sc.nextLine();

                        } while (konfirmasi.equalsIgnoreCase("y"));

                    break;

                case 2 : // pesanan
                        int total = 0;
                        System.out.println("================== Pemesanan ==================");
                        // Jumlah menu yang ingin dibeli
                        System.out.print("Masukkan jumlah item yang ingin dibeli: ");
                        int item = sc.nextInt();
                        sc.nextLine();
                        System.out.println("----------------------------------------------");
                        
                        menuPesan = new String[item];
                        hargaPesan = new int[item];
                        jumlahPesan = new int[item];

                        for (int i = 0; i < item;) {
                            int jumlah;
                            System.out.print("Item " + (i+1) + ": ");
                            String namaItem = sc.nextLine();

                            int hargaSimpan = 0;
                            boolean sesuai = false;
                            for (int j = 0; j < menu.length; j++) {
                                if (menu[j].equalsIgnoreCase(namaItem)) {
                                    System.out.println("Harga 1 " + menu[j] + ": " + harga[j] );
                                    hargaSimpan = harga[j];
                                    namaItem = menu[j];
                                    sesuai = true;
                                    break;
                                }
                            }
                            if (!sesuai) {
                                System.out.println("Menu tidak tersedia, masukkan ulang");
                                continue;
                            }

                            System.out.print("Masukkan jumlah pesanan item " + (i+1) + ": ");
                            jumlah = sc.nextInt();
                            sc.nextLine();
                            System.out.println("----------------------------------------------");

                            int hargaPesanan = jumlah*hargaSimpan;
                            total += hargaPesanan;

                            hargaPesan[i] = hargaPesanan; 
                            menuPesan[i] = namaItem;
                            jumlahPesan[i] = jumlah;
                            i++;
                        }
                        System.out.println("============ Struk ==============");
                        for (int i = 0; i < menuPesan.length; i ++) {
                            System.out.println(menuPesan[i] + "\t| Jumlah pesanan: " +  jumlahPesan[i] + "\t| Harga total item: " + hargaPesan[i] );
                        }
                        System.out.println("Total harga\t: " + total);
                        break;

                case 0 :
                    keluar = true;
                    break;
                
                default: 
                    System.out.println("Input tidak valid, masukkan ulang");
                    break;
            }
        } while (!keluar);

        sc.close();
    }
}

```
PEMESANAN LANGSUNG
``` java

import java.util.Scanner;

public class PemesananCafe1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000}; 
        String[] menuPesan;
        int[] hargaPesan;
        int[] jumlahPesan;

        int total = 0;

        System.out.println("Masukkan jumlah item yang ingin dibeli: ");
        int item = sc.nextInt();
        sc.nextLine();
        menuPesan = new String[item];
        hargaPesan = new int[item];
        jumlahPesan = new int[item];

        for (int i = 0; i < item;) {
            int jumlah = 0;
            System.out.println("Item " + (i+1) + ": ");
            String namaItem = sc.nextLine();

            int hargaSimpan = 0;
            boolean sesuai = false;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(namaItem)) {
                    System.out.println("Harga " + menu[j] + ": " + harga[j] );
                    hargaSimpan = harga[j];
                    namaItem = menu[j];
                    sesuai = true;
                    break;
                }
            }
            if (!sesuai) {
                System.out.println("Menu tidak tersedia, masukkan ulang");
                continue;
            }

            System.out.println("Masukkan jumlah pesanan: ");
            jumlah = sc.nextInt();
            sc.nextLine();

            int hargaPesanan = jumlah*hargaSimpan;
            total += hargaPesanan;

            hargaPesan[i] = hargaPesanan; 
            menuPesan[i] = namaItem;
            jumlahPesan[i] = jumlah;
            i++;
        }

        System.out.println("======== Pesanan =======");
        for (int i = 0; i < menuPesan.length; i ++) {
            System.out.println(menuPesan[i] + "\t| Jumlah pesanan: " +  jumlahPesan[i] + "\t| Harga total item: " + hargaPesan[i] );
        }
        System.out.println("Total harga\t: " + total);
        sc.close();
    }
}

```

Hasil run: 

![Gambar Output Tugas 2](img/t.2.1.png)

![Gambar Output Tugas 2](img/t.2.2.png)

---

## 4: KESIMPULAN

Dari praktikum Jobsheet 9 mengenai Array 1 Dimensi, dapat disimpulkan bahwa:

1. **Array 1 dimensi** memudahkan penyimpanan banyak data bertipe sama dalam satu variabel yang diakses melalui indeks mulai dari `0`, dengan properti `.length` untuk mengetahui jumlah elemen agar terhindar dari error *out of bounds*.
2. **Pengolahan array** dapat memakai `for` loop (untuk mengisi/mengubah nilai dan mengakses indeks), `foreach` loop (lebih ringkas untuk sekadar membaca seluruh elemen), serta `Arrays.toString()` (untuk menampilkan isi array dengan cepat).
3. **Operasi aritmatika pada array** memudahkan perhitungan total, rata-rata (menggunakan *type casting* `(double)` agar hasil desimal akurat), pencarian nilai tertinggi/terendah, serta penentuan status kelulusan.
4. **Algoritma pencarian dan pengurutan** seperti *Linear Search* (dengan `break` agar lebih efisien) dan *Bubble Sort* (*ascending*/*descending*) dapat diterapkan pada array untuk menyelesaikan studi kasus nyata, seperti pengelolaan nilai SIAKAD dan aplikasi pemesanan kafe.


