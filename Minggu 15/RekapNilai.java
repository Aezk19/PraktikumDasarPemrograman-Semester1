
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