import java.util.Scanner;

public class PermutasiPerulangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan huruf/kata: ");
        String teks = sc.nextLine();
        int n = teks.length();

        int[] frekuensi = new int[256];
        for (int i = 0; i < n; i++) {
            frekuensi[teks.charAt(i)]++;
        }
        long hasil = 1;
        int pembilang = 1;

        for (int count : frekuensi) {
            for (int j = 1; j <= count; j++) {
                hasil = hasil * pembilang / j;
                pembilang++;
            }
        }

        System.out.println("Banyak string berbeda yang bisa dibuat: " + hasil);
        sc.close();
    }
}