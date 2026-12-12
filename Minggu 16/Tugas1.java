
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n;

        System.out.print("Masukkan N: ");
        n = sc.nextInt();

        System.out.println(penjumlahanRekursif(n) + " = " + hitungPenjumlahanRekursif(n));
    }

    static String penjumlahanRekursif(int n) {
        if (n == 1) {
            return ("1");
        } else {
            return (penjumlahanRekursif(n - 1) + " + " +  (n * 2 - 1));
        }
    }

    static int hitungPenjumlahanRekursif(int n) {
        if (n == 1) {
            return (1);
        } else {
            return (hitungPenjumlahanRekursif(n - 1) + (n * 2 - 1));
        }
    }
}
