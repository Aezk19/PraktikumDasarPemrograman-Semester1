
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
                nilai[i] = sc.nextInt();;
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
