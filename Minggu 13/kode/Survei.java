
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
