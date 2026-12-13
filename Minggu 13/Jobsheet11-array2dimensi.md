# JOBSHEET 11 - ARRAY 2 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Muhammad Akbar
* **NIM:** 264107020029
* **Kelas / No. Presensi:** TI-1D/21

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.
2. Mahasiswa mampu mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.
3. Mahasiswa mampu memproses array 2 dimensi dengan *nested loop*, baik `for` maupun `foreach`.
4. Mahasiswa mampu membuat array 2 dimensi dengan panjang baris yang berbeda (*jagged array*).
5. Mahasiswa mampu menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, dan Menampilkan Array 2 Dimensi

Membuat program `Bioskop21.java` yang menyimpan nama penonton bioskop mini dengan 4 baris dan 2 kolom kursi, mengisi elemen array, serta menampilkannya.

#### 2.1.1 Kode Program Java

```java
public class Bioskop21 {
    public static void main(String[] args) {

        String[][] penonton = new String[4][2];
        
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 1](img/1.1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!

  * **Jawab:** Tidak, jika menggunakan cara seperti pada kode pengisian elemen array dapat dilakukan dari indeks mana saja asal tidak lebih dari indeks yang telah dibuat.

* **Pertanyaan 2:** Mengapa terdapat `null` pada daftar nama penonton? Jelaskan dari sisi nilai default array.

  * **Jawab:** Karena nilai default Array adalah `null` jika tidak diberi nilai apa-apa.

* **Pertanyaan 3:** Lengkapi pengisian pada langkah 3 jika ada elemen yang belum terisi, lalu jalankan kembali program.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
            System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
            System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
            System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

        }
    }    
    ```

    hasil run: 

    ![Gambar Output Percobaan 1](img/1.1.png)


* **Pertanyaan 4:** Tambahkan kode untuk menampilkan `penonton.length` dan `penonton[0].length` sampai `penonton[3].length` setelah langkah 4. Jelaskan fungsi dari `penonton.length` dan `penonton[0].length`!

  * **Jawab:** 
  ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
            System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
            System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
            System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);
            System.out.println(penonton.length);
            System.out.println(penonton[0].length);
            System.out.println(penonton[1].length);
            System.out.println(penonton[2].length);
            System.out.println(penonton[3].length);
        }
    }
  ```

  hasil run: 

  ![Gambar Output Percobaan 1](img/1.2.png)

  Fungsi dari `penonton.length` adalah untuk menampilkan panjang dari array dimensi pertama/luar.
  Sedangkan fungsi dari `penonton[0].length` sampai `penonton[3].length` adalah untuk menampilkan panjang dari array dimensi kedua.

* **Pertanyaan 5:** Apakah `penonton[0].length`, `penonton[1].length`, `penonton[2].length`, dan `penonton[3].length` memiliki nilai yang sama? Mengapa?

  * **Jawab:** Karena saat inisialisasi panjang array dimensi kedua diisi dengan jumlah nilai/panjang yang sama.

* **Pertanyaan 6:** Modifikasi kode pada pertanyaan 4 untuk menampilkan panjang setiap baris menggunakan `for` loop. Compile, run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
            System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
            System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
            System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

            System.out.println(penonton.length);

            for (int i = 0; i < penonton.length; i++) {
                System.out.println("Panjang baris ke-" + (i + 1) + ": " + penonton[i].length);
            }
        }
    }
    ```

    hasil run: 
    
    ![Gambar Output Percobaan 1](img/1.3.png)

* **Pertanyaan 7:** Modifikasi kode pada pertanyaan 5 untuk menampilkan panjang setiap baris menggunakan `foreach` loop. Compile, run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
            System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
            System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
            System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

            System.out.println(penonton.length);

            for (String[] barisPenonton : penonton) {
                System.out.println("Panjang baris: " + barisPenonton.length);
            }
        }
    }
    ```

    Hasil run: 

    ![Gambar Output Percobaan 1](img/1.3.png)

* **Pertanyaan 8:** Tambahkan kode untuk menampilkan nama penonton pada baris ke-3 (indeks 2) menggunakan `for` loop. Compile, run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.println("Penonton pada baris ke-3: ");

            for (int i = 0; i < penonton[2].length; i++) {
                System.out.println(penonton[2][i]);
            }
        }
    }
    ```
    Hasil run:

    ![Gambar Output Percobaan 1](img/1.4.png)

* **Pertanyaan 9:** Modifikasi kode pada pertanyaan 8 menjadi perulangan dengan `foreach` loop. Compile, run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            System.out.println("Penonton pada baris ke-3: ");

            for (String i : penonton[2]) {
                System.out.println(i);
            }
        }
    }
    ```
    Hasil run:

    ![Gambar Output Percobaan 1](img/1.4.png)

* **Pertanyaan 10:** Modifikasi kode pada pertanyaan 9 untuk menampilkan nama penonton setiap baris. Gunakan `String.join()`, compile, run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    public class Bioskop21 {
        public static void main(String[] args) {

            String[][] penonton = new String[4][2];
            
            penonton[0][0] = "Amin";
            penonton[0][1] = "Bena";
            penonton[1][0] = "Candra";
            penonton[1][1] = "Dela";
            penonton[2][0] = "Eka";
            penonton[2][1] = "Farhan";
            penonton[3][0] = "Gisel";
            penonton[3][1] = "Hana";

            for (int i = 0; i < penonton.length; i++) {
                System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
            }
        }
    }
    ```
    Hasil run:

    ![Gambar Output Percobaan 1](img/1.5.png)

* **Pertanyaan 11:** Menurut Anda, apa kekurangan dan kelebihan `foreach` loop dibandingkan `for` loop?

  * **Jawab:** 
    * **Kelebihan `foreach`:** Sintaks lebih ringkas, mudah dibaca, dan aman dari kesalahan batas indeks (*ArrayIndexOutOfBoundsException*) karena otomatis membaca seluruh elemen dari awal sampai akhir.
    * **Kekurangan `foreach`:** Tidak memiliki nomor indeks, hanya berjalan maju secara berurutan, dan tidak bisa mengubah isi elemen array secara langsung.

* **Pertanyaan 12:** Berapa indeks baris maksimal untuk array `penonton`? Dari mana nilai itu diperoleh?

  * **Jawab:** Indeks baris maksimalnya adalah **3**, diperoleh dari `penonton.length - 1` (`4 - 1`), karena indeks array dimulai dari `0` (indeks baris: 0, 1, 2, 3).

* **Pertanyaan 13:** Berapa indeks kolom maksimal untuk array `penonton`? Apakah nilainya sama untuk setiap baris?

  * **Jawab:** Indeks kolom maksimalnya adalah **1** (dari `penonton[i].length - 1 = 2 - 1`). **Ya, nilainya sama untuk setiap baris** karena array diinstansiasi secara persegi dengan `new String[4][2]` sehingga semua baris memiliki 2 kolom.

* **Pertanyaan 14:** Apa fungsi dari `String.join()`? Jelaskan parameter yang diterimanya.

  * **Jawab:** `String.join()` berfungsi menggabungkan beberapa `String` (misalnya elemen array) menjadi satu `String` utuh dengan pemisah tertentu. Method ini menerima 2 parameter:
    1. **Delimiter (pemisah):** teks yang disisipkan di antara elemen, misalnya `", "`.
    2. **Elemen-elemen `String`:** kumpulan teks yang akan digabung (bisa berupa array seperti `penonton[i]`, varargs, atau `Iterable`).

* **Pertanyaan Diskusi:**
  1. Pada Langkah 2, semua baris dibuat dengan `new String[4][2]`. Jika Anda menulis `penonton[1] = null;` lalu memanggil `penonton[1].length`, apa yang terjadi? Bandingkan dengan `penonton[1][0] = null;`. Jelaskan perbedaan antara baris yang `null` dan elemen yang `null`.
  2. Apakah `penonton.length` dapat berubah setelah array dibuat? Bagaimana jika Anda ingin menambah baris? Diskusikan batasan array di Java.

  * **Jawab:** 
    1. Jika `penonton[1] = null;` lalu dipanggil `penonton[1].length`, akan terjadi error **`NullPointerException`** karena objek array pada baris indeks 1 sudah tidak ada (`null`), sehingga properti `.length` tidak dapat diakses. Berbeda dengan `penonton[1][0] = null;`, array baris indeks 1 masih ada sehingga `penonton[1].length` tetap bisa dipanggil (bernilai `2`), hanya isi elemen kolom ke-0 yang kosong. Jadi, **baris yang `null`** berarti wadah array barisnya tidak ada, sedangkan **elemen yang `null`** berarti wadah barisnya ada tetapi salah satu isinya kosong.
    2. **Tidak**, `penonton.length` bersifat tetap (*fixed size*) setelah array dibuat di Java. Jika ingin menambah baris, harus dibuat array baru dengan ukuran lebih besar lalu menyalin isi array lama ke array baru tersebut (atau memakai struktur data dinamis seperti `ArrayList`).

---

### 2.2 Percobaan 2: Scanner dan Perulangan untuk Input dan Output Array 2 Dimensi

Melanjutkan Percobaan 1 pada file `BioskopWithScanner21.java` dengan memasukkan data penonton (nama, baris, dan kolom) melalui keyboard menggunakan `Scanner` dan perulangan.

#### 2.2.1 Kode Program Java

```java

import java.util.Scanner;

public class BioskopWithScanner21 {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
        
        while (true) { 
            System.out.print("Masukkan nama: ");
            nama = sc.nextLine();
            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = sc.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}

```

#### 2.2.2 Hasil Running / Screenshot Output
![Gambar Output Percobaan 2](img/2.1.png)


#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array dari `Scanner` harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!

  * **Jawab:** **Tidak harus berurutan.** Karena `baris` dan `kolom` dimasukkan langsung oleh pengguna lalu disimpan ke `penonton[baris - 1][kolom - 1]`, elemen array dapat diisi pada posisi mana saja selama indeksnya masih berada dalam rentang ukuran array (`0`–`3` untuk baris dan `0`–`1` untuk kolom).

* **Pertanyaan 2:** Modifikasi program agar menampilkan menu berikut:
  - Menu 1: Input data penonton
  - Menu 2: Tampilkan daftar penonton
  - Menu 3: Exit

  * **Jawab:** 

    ```java
    import java.util.Scanner;

    public class BioskopWithScannerMenu21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner (System.in);

            int baris, kolom;
            String nama;
            String[][] penonton = new String[4][2];
            byte menu;

            do { 
                System.out.println("===================================");
                System.out.println("1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit");
                System.out.print("Masukkan kode menu: ");
                menu = sc.nextByte();
                sc.nextLine();
                System.out.println("-----------------------------------");

                switch (menu) {

                    case 1 :
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();
                        System.out.println("-----------------------------------");

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Tidak ada kursi pada baris atau kolom tersebut");
                        } else if (penonton[baris - 1][kolom - 1] == null) {
                            penonton[baris - 1][kolom - 1] = nama;
                        } else {
                            System.out.println("Kursi sudah ditempati");
                            System.out.println("-----------------------------------");
                        }

                        break;
                    
                    case 2 :
                        for (String[] barisPenonton : penonton) {
                            for (String namaPenonton : barisPenonton) {
                                if (namaPenonton == null) {
                                    System.out.print("***\t");
                                } else {
                                    System.out.print(namaPenonton + "\t");
                                }
                            }
                            System.out.println();
                        }
                        System.out.println("-----------------------------------");

                        break;
                    
                    case 3 : 
                        System.out.println("Anda keluar dari menu");
                        System.out.println("===================================");

                        break;

                    default:
                        System.out.println("Input tidak valid");
                }

            } while (menu != 3);
            sc.close();
        }
    }

    ```

* **Pertanyaan 3:** Modifikasi program untuk menangani nomor baris atau kolom yang tidak tersedia (misalnya baris 7 atau kolom 0).

  * **Jawab:** 

    ```java
    import java.util.Scanner;

    public class BioskopWithScannerMenu21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int baris, kolom;
            String nama;
            String[][] penonton = new String[4][2];
            byte menu;

            do {
                System.out.println("===================================");
                System.out.println("1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit");
                System.out.print("Masukkan kode menu: ");
                menu = sc.nextByte();
                sc.nextLine();
                System.out.println("-----------------------------------");

                switch (menu) {

                    case 1:
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();
                        System.out.println("-----------------------------------");

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Tidak ada kursi pada baris atau kolom tersebut");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                        }

                        break;

                    case 2:
                        for (String[] barisPenonton : penonton) {
                            for (String namaPenonton : barisPenonton) {
                                System.out.print(namaPenonton + "\t");
                            }
                            System.out.println();
                        }
                        System.out.println("-----------------------------------");

                        break;

                    case 3:
                        System.out.println("Anda keluar dari menu");
                        System.out.println("===================================");

                        break;

                    default:
                        System.out.println("Input tidak valid");
                }

            } while (menu != 3);
            sc.close();
        }
    }
    ```

* **Pertanyaan 4:** Pada menu 1, tampilkan peringatan jika kursi yang dipilih sudah terisi penonton lain, lalu minta baris dan kolom kembali.

  * **Jawab:** 

    ```java
    import java.util.Scanner;

    public class BioskopWithScannerMenu21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int baris, kolom;
            String nama;
            String[][] penonton = new String[4][2];
            byte menu;

            do {
                System.out.println("===================================");
                System.out.println("1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit");
                System.out.print("Masukkan kode menu: ");
                menu = sc.nextByte();
                sc.nextLine();
                System.out.println("-----------------------------------");

                switch (menu) {

                    case 1:
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            System.out.print("Masukkan baris: ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom: ");
                            kolom = sc.nextInt();
                            sc.nextLine();
                            System.out.println("-----------------------------------");

                            if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                                System.out.println("Tidak ada kursi pada baris atau kolom tersebut");
                                System.out.println("-----------------------------------");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah ditempati, silakan masukkan baris dan kolom kembali");
                                System.out.println("-----------------------------------");
                            } else {
                                penonton[baris - 1][kolom - 1] = nama;
                                break;
                            }
                        }

                        break;

                    case 2:
                        for (String[] barisPenonton : penonton) {
                            for (String namaPenonton : barisPenonton) {
                                System.out.print(namaPenonton + "\t");
                            }
                            System.out.println();
                        }
                        System.out.println("-----------------------------------");

                        break;

                    case 3:
                        System.out.println("Anda keluar dari menu");
                        System.out.println("===================================");

                        break;

                    default:
                        System.out.println("Input tidak valid");
                }

            } while (menu != 3);
            sc.close();
        }
    }
    ```

* **Pertanyaan 5:** Pada menu 2, jika sebuah kursi kosong (`null`), tampilkan `***` sebagai pengganti `null`.

  * **Jawab:** 

    ```java
    import java.util.Scanner;

    public class BioskopWithScannerMenu21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int baris, kolom;
            String nama;
            String[][] penonton = new String[4][2];
            byte menu;

            do {
                System.out.println("===================================");
                System.out.println("1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit");
                System.out.print("Masukkan kode menu: ");
                menu = sc.nextByte();
                sc.nextLine();
                System.out.println("-----------------------------------");

                switch (menu) {

                    case 1:
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            System.out.print("Masukkan baris: ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom: ");
                            kolom = sc.nextInt();
                            sc.nextLine();
                            System.out.println("-----------------------------------");

                            if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                                System.out.println("Tidak ada kursi pada baris atau kolom tersebut");
                                System.out.println("-----------------------------------");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah ditempati, silakan masukkan baris dan kolom kembali");
                                System.out.println("-----------------------------------");
                            } else {
                                penonton[baris - 1][kolom - 1] = nama;
                                break;
                            }
                        }

                        break;

                    case 2:
                        for (String[] barisPenonton : penonton) {
                            for (String namaPenonton : barisPenonton) {
                                if (namaPenonton == null) {
                                    System.out.print("***\t");
                                } else {
                                    System.out.print(namaPenonton + "\t");
                                }
                            }
                            System.out.println();
                        }
                        System.out.println("-----------------------------------");

                        break;

                    case 3:
                        System.out.println("Anda keluar dari menu");
                        System.out.println("===================================");

                        break;

                    default:
                        System.out.println("Input tidak valid");
                }

            } while (menu != 3);
            sc.close();
        }
    }
    ```

* **Pertanyaan Diskusi:**
  1. Jika pengguna mengetik huruf pada prompt baris, `nextInt()` akan melempar `InputMismatchException`. Coba, lalu diskusikan bagaimana program seharusnya menangani kesalahan input ini.
  2. Jika jumlah baris dan kolom kursi ditentukan oleh pengguna saat program berjalan, bagian mana dari kode yang harus diubah? Mengapa array 2 dimensi tidak bisa diubah ukurannya setelah dibuat?

  * **Jawab:** 
    1. Program dapat menanganinya dengan blok `try-catch (InputMismatchException e)` lalu membuang input yang salah dari buffer dengan `sc.nextLine()`, atau mengecek terlebih dahulu memakai `sc.hasNextInt()` di dalam perulangan sebelum memanggil `sc.nextInt()`, lalu meminta pengguna memasukkan angka ulang.
    2. Bagian yang diubah adalah menambahkan input `Scanner` untuk membaca `jumlahBaris` dan `jumlahKolom` sebelum instansiasi, mengubah `new String[4][2]` menjadi `new String[jumlahBaris][jumlahKolom]`, serta memakai `penonton.length` dan `penonton[i].length` untuk batas perulangan dan validasi. Array 2 dimensi tidak bisa diubah ukurannya setelah dibuat karena Java mengalokasikan ukuran memori tetap (*fixed size*) saat instansiasi dengan `new`.

---

### 2.3 Percobaan 3: Array 2 Dimensi dengan Panjang Baris Berbeda

Membuat program `MyNumbers.java` yang mengimplementasikan *jagged array* (`myNumbers`) dengan 3 baris yang memiliki jumlah kolom berbeda (5, 3, dan 1 kolom), serta menampilkannya dengan `Arrays.toString()`.

#### 2.3.1 Kode Program Java

```java
import java.util.Arrays;

public class MyNumbers {
    public static void main(String[] args) {
        int[][] myNumbers = new int [3][];
        myNumbers[0] = new int [5];
        myNumbers[1] = new int [3];
        myNumbers[2] = new int [1];

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }
    }
}

```

#### 2.3.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 3](img/3.1.png)


#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa fungsi dari `Arrays.toString()`?

  * **Jawab:** `Arrays.toString()` berfungsi mengubah isi array 1 dimensi menjadi teks (`String`) dengan format `[elemen1, elemen2, ...]` agar mudah ditampilkan tanpa perlu membuat perulangan manual untuk tiap elemen.

* **Pertanyaan 2:** Pada Kode 16, `Arrays.toString()` dipanggil pada `myNumbers[i]`. Ganti pemanggilannya menjadi `Arrays.toString(myNumbers)`, lalu compile dan jalankan. Apa yang tampil? Jelaskan.

  * **Jawab:** Yang tampil bukanlah angka-angka elemennya, melainkan alamat referensi objek (*hashcode*) dari tiap baris array, misalnya `[[I@1b6d3586, [I@4554617c, [I@74a14482]`. Hal ini terjadi karena `myNumbers` adalah array 2 dimensi (berisi objek array `int[]`), sedangkan `Arrays.toString()` hanya membaca satu tingkat terluar tanpa masuk ke elemen array di dalamnya.

* **Pertanyaan 3:** Jalankan juga `System.out.println(Arrays.deepToString(myNumbers));`. Bandingkan hasilnya dengan Kode 16. Mengapa `deepToString()` diperlukan untuk array 2 dimensi?

  * **Jawab:** Hasil `Arrays.deepToString(myNumbers)` adalah `[[0, 0, 0, 0, 0], [0, 0, 0], [0]]` dalam satu baris, sedangkan Kode 16 mencetak masing-masing baris secara terpisah. `deepToString()` diperlukan untuk array 2 dimensi karena method ini menelusuri array secara rekursif hingga elemen terdalam, bukan hanya mencetak referensi objek array baris seperti `Arrays.toString()`.

* **Pertanyaan 4:** Apa nilai default untuk elemen array dengan tipe data `int`?

  * **Jawab:** Nilai default untuk elemen array bertipe `int` adalah **`0`**.

* **Pertanyaan 5:** Tambahkan kode untuk menampilkan panjang setiap baris menggunakan `for` loop. Compile dan run, lalu amati hasilnya.

  * **Jawab:** 

    ```java
    import java.util.Arrays;

    public class MyNumbers {
        public static void main(String[] args) {
            int[][] myNumbers = new int[3][];
            myNumbers[0] = new int[5];
            myNumbers[1] = new int[3];
            myNumbers[2] = new int[1];

            for (int i = 0; i < myNumbers.length; i++) {
                System.out.println(Arrays.toString(myNumbers[i]));
            }

            for (int i = 0; i < myNumbers.length; i++) {
                System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
            }
        }
    }
    ```

    Output panjang baris yang tampil adalah `Panjang baris ke-1: 5`, `Panjang baris ke-2: 3`, dan `Panjang baris ke-3: 1`.

* **Pertanyaan 6:** Array `myNumbers` memiliki panjang yang berbeda untuk setiap barisnya. Apakah panjang array dapat dimodifikasi setelah diinstansiasi? Jelaskan.

  * **Jawab:** **Tidak.** Panjang sebuah objek array bersifat tetap (*fixed size*) setelah diinstansiasi. Meskipun pada *jagged array* tiap baris boleh dibuat dengan ukuran berbeda, setelah baris tersebut diinstansiasi ukurannya tidak dapat ditambah atau dikurangi secara langsung tanpa menggantinya dengan objek array baru.

* **Pertanyaan 7:** Jalankan `myNumbers[0] = new int[7];` setelah instansiasi, lalu cetak `myNumbers.length` dan `myNumbers[0].length`. Bagian mana yang berubah? Mengapa?

  * **Jawab:** Yang berubah adalah **`myNumbers[0].length`** (dari `5` menjadi `7`), sedangkan **`myNumbers.length`** tetap **`3`**. Hal ini karena `myNumbers[0] = new int[7];` mengganti referensi baris ke-0 agar menunjuk ke objek array baru berkapasitas 7 elemen, sementara jumlah baris array utamanya tetap 3.

* **Pertanyaan Diskusi:**
  1. Jalankan kode berikut: `int[][] salinan = myNumbers; salinan[0][0] = 99; System.out.println(myNumbers[0][0]);`. Mengapa nilai `myNumbers` ikut berubah? Apa perbedaannya dengan menyalin nilai satu per satu menggunakan perulangan?
  2. Jika Anda ingin menyalin array 2 dimensi secara benar, bagaimana kode penyalinannya? Apakah `clone()` sudah cukup? Coba uji dengan array yang berisi array.

  * **Jawab:** 
    1. Nilai `myNumbers[0][0]` ikut berubah menjadi `99` karena `int[][] salinan = myNumbers;` hanya menyalin **referensi (alamat memori)**, sehingga kedua variabel menunjuk ke objek array yang sama. Jika disalin satu per satu dengan perulangan (*deep copy*), data ditempatkan di array baru pada memori terpisah sehingga perubahan pada `salinan` tidak memengaruhi `myNumbers`.
    2. Memanggil `myNumbers.clone()` saja **belum cukup** karena hanya melakukan *shallow copy* (array luarnya baru, tetapi tiap baris di dalamnya masih menunjuk ke referensi baris yang sama). Untuk *deep copy*, tiap baris juga harus disalin menggunakan perulangan:

       ```java
       int[][] salinan = new int[myNumbers.length][];
       for (int i = 0; i < myNumbers.length; i++) {
           salinan[i] = myNumbers[i].clone();
       }
       ```

---

### 2.4 Percobaan 4: Studi Kasus SIAKAD

Membuat program `SIAKAD21.java` untuk memasukkan nilai 3 mata kuliah bagi 4 orang mahasiswa ke dalam array 2 dimensi, kemudian menghitung dan menampilkan nilai rata-rata setiap mahasiswa serta rata-rata setiap mata kuliah.

#### 2.4.1 Kode Program Java

```java
import java.util.Scanner;

public class SIAKAD21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] nilai = new int[4][3];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
}
```

#### 2.4.2 Hasil Running / Screenshot Output

![Gambar Output Percobaan 4](img/4.1.png)


#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Bagaimana jika jumlah mahasiswa dan jumlah mata kuliah berubah? Modifikasi program SIAKAD agar jumlah mahasiswa dan mata kuliah dapat ditentukan saat program berjalan.

  * **Jawab:** 

    ```java
    import java.util.Scanner;

    public class SIAKAD21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Masukkan jumlah mahasiswa: ");
            int jumlahMahasiswa = sc.nextInt();
            System.out.print("Masukkan jumlah mata kuliah: ");
            int jumlahMataKuliah = sc.nextInt();

            int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

            for (int i = 0; i < nilai.length; i++) {
                System.out.println("\nInput nilai mahasiswa ke-" + (i + 1));
                double totalPerSiswa = 0;

                for (int j = 0; j < nilai[i].length; j++) {
                    System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                    nilai[i][j] = sc.nextInt();
                    totalPerSiswa += nilai[i][j];
                }

                System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
            }

            System.out.println("\n========================================");
            System.out.println("Rata-rata nilai setiap mata kuliah:");

            for (int j = 0; j < nilai[0].length; j++) {
                double totalPerMatkul = 0;

                for (int i = 0; i < nilai.length; i++) {
                    totalPerMatkul += nilai[i][j];
                }

                System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
            }
        }
    }
    ```

* **Pertanyaan Diskusi:**
  1. Pada Kode 20, variabel `totalPerSiswa` dideklarasikan di dalam loop luar. Apa yang terjadi jika deklarasinya dipindah ke luar loop? Jelaskan dengan contoh nilai.
  2. Jika ada nilai yang belum diisi (bernilai 0 secara default), bagaimana pengaruhnya terhadap rata-rata? Diskusikan apakah program perlu membedakan "belum diisi" dari "nilainya 0".

  * **Jawab:** 
    1. Jika `double totalPerSiswa = 0;` dipindah ke luar loop tanpa di-reset di tiap iterasi, nilainya akan **terus terakumulasi** dari mahasiswa sebelumnya sehingga rata-rata mahasiswa berikutnya salah. Contoh: mahasiswa ke-1 nilainya `80, 80, 80` (`totalPerSiswa = 240`, rata-rata `80.0`), lalu mahasiswa ke-2 nilainya `60, 60, 60`; karena tidak di-reset, `totalPerSiswa` menjadi `240 + 180 = 420` sehingga rata-rata mahasiswa ke-2 tampil `420 / 3 = 140.0` (seharusnya `60.0`).
    2. Nilai yang belum diisi (`0` secara default) akan ikut terhitung dalam pembagian sehingga **menurunkan rata-rata secara tidak akurat**. Oleh karena itu, program **perlu membedakan** antara "belum diisi" dan "nilainya 0", misalnya dengan memberi nilai penanda `-1` untuk yang belum diisi (atau memakai `Integer[][]` bernilai `null`) lalu hanya menghitung rata-rata dari nilai yang benar-benar sudah terisi.

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Implementasi flowchart latihan survei (10 responden dan 6 pertanyaan dengan jawaban 1 sampai 5) menggunakan array 2 dimensi untuk menyimpan hasil survei serta menampilkan nilai rata-rata per responden, per pertanyaan, dan secara keseluruhan.

### 3.1 Implementasi Kode Tugas

#### Tugas 1 - Program Survei Kepuasan

```java

import java.util.Scanner;

public class Survei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int survei[][] = new int [10][6];
        double rata2Pertanyaan[] = new double [6];
        int totalPertanyaan[] = new int [6];
        double rata2Responden[] = new double[10];
        int total = 0;
        int totalResponden;
        double rata2total;

        System.out.println("================================");
        System.out.println("Hasil Survei");
        for (int i = 0; i < survei.length; i++) {
            totalResponden = 0;
            System.out.println("--------------------------------");
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[0].length; j++) {
                do {
                    System.out.print("Masukkan nilai(1-5) dari pertanyaan ke-" + (j + 1) + ": ");
                    survei[i][j] = sc.nextInt();
                    if (survei[i][j] < 1 || survei[i][j] > 5) System.out.println("Input tidak valid, ulangi input nilai (1-5)");
                } while (survei[i][j] < 1 || survei[i][j] > 5);
                totalResponden += survei [i][j];
                total += survei[i][j];
                totalPertanyaan[j] += survei[i][j];
                rata2Pertanyaan[j] = (double)totalPertanyaan[j] / survei.length;
            }
            rata2Responden[i] = (double)totalResponden / survei[i].length;
        }
        rata2total = (double)total / (survei.length*survei[0].length);

        System.out.println("--------------------------------");
        for (int i = 0; i < survei.length; i++) {
            System.out.printf("Rata-rata dari responden ke-" + (i + 1) + ": %.2f", rata2Responden[i]);
            System.out.println();
        }
        System.out.println("--------------------------------");
        for (int i = 0; i < survei[0].length; i ++){
            System.out.printf("Rata-rata dari pertanyaan ke-" + (i + 1) + ": %.2f", rata2Pertanyaan[i]);
            System.out.println();
        }
        
        System.out.println("--------------------------------");
        System.out.printf("Rata-rata dari total seluruh nilai dari tiap pertanyaan: %.2f",rata2total);
        System.out.println();
        System.out.println("================================");
        sc.close();
    }
}

```

Hasil run:

![Gambar Output tugas 1](img/5.1.png)

![Gambar Output tugas 1](img/5.2.png)

![Gambar Output tugas 1](img/5.3.png)

![Gambar Output tugas 1](img/5.4.png)



---

## 4: REFLEKSI

1. Sebutkan dua situasi nyata yang cocok dimodelkan dengan array 2 dimensi, dan jelaskan apa yang menjadi baris serta kolomnya.
   * **Jawab:** 
     * **Denah kursi bioskop atau ruang kelas:** baris menyatakan deretan kursi (baris ke-1, ke-2, dst.) dan kolom menyatakan posisi nomor kursi pada setiap deret.
     * **Tabel nilai mahasiswa (SIAKAD):** baris menyatakan daftar mahasiswa dan kolom menyatakan daftar mata kuliah.

2. Apa perbedaan utama antara array 2 dimensi yang persegi dan *jagged array*? Berikan satu contoh penggunaan untuk masing-masing.
   * **Jawab:** Pada **array 2 dimensi persegi**, semua baris memiliki jumlah kolom yang sama (contoh: nilai 4 mahasiswa untuk 3 mata kuliah yang sama). Sedangkan pada ***jagged array***, setiap baris boleh memiliki jumlah kolom berbeda (contoh: daftar nama mahasiswa per kelas yang jumlah anggotanya berbeda-beda di tiap kelas).

3. Di bagian mana pada jobsheet ini Anda paling sering melakukan kesalahan indeks? Bagaimana cara mencegahnya?
   * **Jawab:** Kesalahan indeks paling sering terjadi saat lupa bahwa indeks dimulai dari `0` (misalnya mengakses baris ke-3 memakai indeks `[3]` padahal seharusnya `[2]`, atau lupa mengonversi input `baris - 1` dan `kolom - 1`), serta tertukar antara indeks baris dan kolom pada *nested loop*. Cara mencegahnya adalah selalu memakai `.length` dan `[i].length` sebagai batas perulangan (bukan angka tetap), teliti membedakan nomor urut (mulai `1`) dengan indeks (mulai `0`), serta menambahkan validasi rentang sebelum mengakses elemen array.

---

## 5: KESIMPULAN

Dari praktikum Jobsheet 11 mengenai Array 2 Dimensi, dapat disimpulkan bahwa:

1. **Array 2 dimensi** adalah array di dalam array yang diakses menggunakan indeks baris dan kolom (dimulai dari `0`), memiliki ukuran tetap (*fixed size*), serta nilai default `null` untuk tipe referensi (`String`) dan `0` untuk tipe `int`.
2. **Pengolahan elemen array 2 dimensi** dapat dilakukan dengan *nested loop* (`for` saat memerlukan indeks atau mengubah isi, dan `foreach` saat hanya membaca seluruh elemen secara ringkas), serta method bantu seperti `String.join()`, `Arrays.toString()`, dan `Arrays.deepToString()`.
3. **Validasi batas indeks** menggunakan `array.length` (jumlah baris) dan `array[i].length` (jumlah kolom) serta pengecekan nilai `null` penting diterapkan agar program terhindar dari `ArrayIndexOutOfBoundsException` dan `NullPointerException`.
4. ***Jagged array*** memungkinkan tiap baris memiliki panjang kolom berbeda, dan penyalinan array 2 dimensi harus dilakukan secara *deep copy* (menyalin tiap baris) agar perubahan pada salinan tidak ikut mengubah array asli.
5. **Penerapan pada studi kasus nyata** seperti denah bioskop, rekap nilai SIAKAD, dan survei kepuasan menunjukkan kegunaan array 2 dimensi untuk mengolah data berbentuk tabel serta menghitung rata-rata per baris, per kolom, dan keseluruhan.
