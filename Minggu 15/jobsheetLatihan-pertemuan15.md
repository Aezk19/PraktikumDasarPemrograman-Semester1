# JOBSHEET LATIHAN - PERTEMUAN 15
## ARRAY 1 DIMENSI, ARRAY 2 DIMENSI, DAN FUNCTION

**Identitas Mahasiswa:**

* **Nama:** Muhammad Akbar
* **NIM:** 264107020029
* **Kelas / No. Presensi:** TI-1D/21

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan *function* dalam bahasa Java.
2. Mahasiswa mampu memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus.
3. Mahasiswa mampu memisahkan logika program ke dalam *function* yang dipanggil dari `main`.

---

## 2: TUGAS LATIHAN

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

* [x] **Tugas 1:** Evaluasi Kecepatan Internet Satu Pelanggan (`KecepatanInternet.java`) menggunakan array 1 dimensi serta fungsi `hitungRataRata` dan `tampilkanStatus`.
* [x] **Tugas 2:** Rekap Jam Kerja Beberapa Pegawai (`Pegawai21.java`) menggunakan array 2 dimensi serta fungsi `cariJamMaksimal` dan `tentukanStatusLembur`.
* [x] **Tugas 3:** Rekap Nilai Mahasiswa Menggunakan Function (`RekapNilai.java`) dengan input dinamis serta fungsi `hitungNilaiAkhir` dan `tentukanStatus`.

---

### 2.1 Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan

Membuat program `KecepatanInternet.java` untuk menguji kecepatan koneksi satu pelanggan sebanyak 5 kali (dalam Mbps), menghitung jumlah uji yang gagal (bernilai 0), menghitung rata-rata kecepatan dari uji yang berhasil menggunakan fungsi `hitungRataRata`, serta menentukan status `LAYAK` (jika rata-rata $\ge 20$) atau `TIDAK LAYAK` menggunakan fungsi `tampilkanStatus`.

#### 2.1.1 Kode Program Java

```java
import java.util.Scanner;

public class KecepatanInternet {

    public static void main(String[] args){
		Scanner sc = new Scanner (System.in);
		double[] hasilTes = new double[5];
		int gagal = 0;
		
		for (int i = 0; i < hasilTes.length; i++) {
			System.out.print("Masukkan kecepatan ke-" + (i + 1) + " (Mbps): ");
			hasilTes[i] = sc.nextDouble();
			if (hasilTes[i] == 0) {
				gagal++;
			}
		}
		
		System.out.println("Hasil tes gagal(0): " + gagal);
		double rataRata = hitungRataRata(hasilTes, gagal);
		System.out.println("Rata-rata: " + rataRata);
		String status = tampilkanStatus(rataRata);
		System.out.println("Status: " + status);
		
    }
	
	public static double hitungRataRata (double[] hasilTes, int gagal) {
		
		double total = 0;
		int berhasil = hasilTes.length - gagal;
			
		for (double nilai : hasilTes) {
			total += nilai;
		}
		
		if (berhasil == 0) {
			return 0;
		}
		return total / berhasil;
	}
	
	public static String tampilkanStatus (double rataRata) {
		String status;
		if (rataRata >= 20) {
			status = "LAYAK";
		} else {
			status = "TIDAK LAYAK";
		}
		return status;
	}
}
```

#### 2.1.2 Hasil Running / Screenshot Output

![Gambar Output tugas 1](img/1.1.png)


---

### 2.2 Tugas 2: Rekap Jam Kerja Beberapa Pegawai

Membuat program `Pegawai21.java` untuk merekap jam kerja beberapa pegawai selama 5 hari kerja ke dalam array 2 dimensi `[jumlahPegawai][5]` dengan validasi jam kerja 0–12. Menampilkan jam kerja terbanyak per pegawai menggunakan fungsi `cariJamMaksimal`, status `LEMBUR` (total $> 40$) atau `TIDAK LEMBUR` menggunakan fungsi `tentukanStatusLembur`, serta total jam kerja seluruh pegawai per hari dan hari dengan total jam kerja tertinggi.

#### 2.2.1 Kode Program Java

```java
import java.util.Scanner;

public class Pegawai21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        int[][] jamKerja = new int[jumlahPegawai][5];
        String[] nama = new String[jumlahPegawai];
        int[] totalHari = new int[5];

        for (int p = 0; p < jumlahPegawai; p++) {
            System.out.print("Masukkan nama: ");
            nama[p] = sc.nextLine();
            int totalJam = 0;

            for (int h = 0; h < 5; h++) {
                int jam = 0;
                while (true) {
                    System.out.print("Masukkan jam kerja hari ke-" + (h + 1) + ": ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Input tidak valid!");
                    } else {
                        break;
                    }
                }
                jamKerja[p][h] = jam;
                totalJam += jam;
                totalHari[h] += jam;
            }
            sc.nextLine();

            System.out.println("Total jam kerja: " + totalJam);
            int jamMaksimal = cariJamMaksimal(jamKerja[p]);
            String status = tentukanStatusLembur(totalJam);
            System.out.println("Jam kerja maksimal: " + jamMaksimal);
            System.out.println("Status lembur: " + status);
        }

        // Cetak total jam kerja tiap hari
        for (int h = 0; h < 5; h++) {
            System.out.println("Total jam kerja hari ke-" + (h + 1) + ": " + totalHari[h]);
        }

        // Cetak hari dengan total jam kerja tertinggi
        int maks = totalHari[0];
        int idxMaks = 0;
        for (int i = 1; i < totalHari.length; i++) {
            if (totalHari[i] > maks) {
                maks = totalHari[i];
                idxMaks = i;
            }
        }
        System.out.println("Jam kerja maksimal dari seluruh pegawai: " + maks + ", pada hari ke-" + (idxMaks + 1));

        sc.close();
    }

    static int cariJamMaksimal(int[] jamKerjaPegawai) {
        int maks = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > maks) {
                maks = jamKerjaPegawai[i];
            }
        }
        return maks;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

}

```

#### 2.2.2 Hasil Running / Screenshot Output

![Gambar Output tugas 2](img/2.1.png)

---

### 2.3 Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function

Membuat program `RekapNilai.java` untuk merekap nilai akhir mahasiswa secara dinamis (`Tambah mahasiswa? (y/t)`). Menginput nama, nilai Kuis, UTS, UAS, dan 5 nilai Tugas (validasi 0–100), menghitung Nilai Akhir ($NA = 35\%\text{ Kuis} + 15\%\text{ UTS} + 30\%\text{ UAS} + 20\%\text{ rata-rata Tugas}$) menggunakan fungsi `hitungNilaiAkhir`, menentukan status `LULUS` ($NA > 50$) atau `TIDAK LULUS` menggunakan fungsi `tentukanStatus`, serta menampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus di akhir program.

#### 2.3.1 Kode Program Java

```java

import java.util.Scanner;

public class RekapNilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int lulus = 0;
        int tidakLulus = 0;

        while (true) {
            System.out.print("Masukkan nama: ");
            String nama = sc.nextLine();

            int[] nilai = new int[3];
            for (int i = 0; i < 3; i++) {
                do {
                    System.out.print("Masukkan nilai "+ (i + 1) + "(1 = Kuis, 2 = UTS, 3 = UAS): ");
                    nilai[i] = sc.nextInt();
                        if (nilai[i] < 0 || nilai[i] > 100) {
                            System.out.println("Nilai yang diinput invalid, mohon diulang");
                        }
                } while (nilai[i] < 0 || nilai[i] > 100);     
            }

            int totalNilaiTugas = 0;
            for (int j = 0; j < 5; j++) {
                int nilaiTugas;
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (j + 1) + ": ");
                    nilaiTugas = sc.nextInt();
                    if (nilaiTugas < 0 || nilaiTugas > 100) {
                        System.out.println("Nilai yang diinput invalid, mohon diulang");
                    }
                } while (nilaiTugas < 0 || nilaiTugas > 100);
                totalNilaiTugas += nilaiTugas;
            }
            sc.nextLine();
            
            double rataRataTugas = (double)totalNilaiTugas/5;
            double nilaiAkhir = hitungNilaiAkhir(nilai, rataRataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("Nama\t\t: " + nama);
            System.out.println("Nilai Akhir\t: "  + nilaiAkhir);
            System.out.println("Status\t\t: " +status);
            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            System.out.print("Ingin input nilai mahasiswa lagi?(y/t): ");
            String lanjut = sc.nextLine();
            if (lanjut.equalsIgnoreCase("t")) {
                break;
            } 
        }
        
        System.out.println("Jumlah mahasiswa yang diinput: " + jumlahMahasiswa);
        System.out.println("Jumlah mahasiswa lulus: " + lulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + tidakLulus);
    }

    static double hitungNilaiAkhir(int[] nilai, double rataRataTugas) {
        double nilaiAkhir = (nilai[0]*0.35) + (nilai[1]*0.15) + (nilai[2]*0.3) + (rataRataTugas*0.2);
        return nilaiAkhir;
    }

    static String tentukanStatus(double nilaiAkhir) {
        String status;
        if (nilaiAkhir > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
}
```

#### 2.3.2 Hasil Running / Screenshot Output

![Gambar Output tugas 3](img/3.1.png)

---

## 3: KESIMPULAN

Dari praktikum Jobsheet Latihan Pertemuan 15 mengenai Array 1 Dimensi, Array 2 Dimensi, dan Function, dapat disimpulkan bahwa:

1. **Pemilihan struktur array yang tepat** mempermudah pengelolaan data sesuai kebutuhan studi kasus: **array 1 dimensi** cocok untuk satu deret data (seperti 5 hasil tes kecepatan internet pada `KecepatanInternet` dan komponen nilai pada `RekapNilai`), sedangkan **array 2 dimensi** cocok untuk data berbentuk tabel baris dan kolom (seperti rekap jam kerja beberapa pegawai selama 5 hari pada `Pegawai21`).
2. **Pemisahan logika ke dalam *function*** (seperti `hitungRataRata`, `cariJamMaksimal`, `tentukanStatusLembur`, `hitungNilaiAkhir`, dan `tentukanStatus`) membuat fungsi `main` lebih ringkas, program lebih terstruktur, mudah dibaca, dan mudah dikembangkan.
3. **Penggabungan array, perulangan, validasi input, dan *function*** efektif untuk menyelesaikan studi kasus nyata secara akurat, termasuk menangani kasus khusus seperti hasil tes gagal bernilai `0`, validasi rentang input (`0–12` untuk jam kerja dan `0–100` untuk nilai), serta rekap jumlah data secara dinamis.
