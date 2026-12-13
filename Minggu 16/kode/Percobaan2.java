import java.util.Scanner;

public class Percobaan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.print("Rekursif : ");
        int hasilRekursif = hitungPangkat(bilangan, pangkat);
        System.out.println(" = " + hasilRekursif);

        System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
        sc.close();
    }

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }
}
