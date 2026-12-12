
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
