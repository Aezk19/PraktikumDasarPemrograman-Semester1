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
