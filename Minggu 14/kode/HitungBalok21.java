import java.util.Scanner;

public class HitungBalok21 {

    static int hitungLuas(int pjg, int lb) {
        return pjg * lb;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        return hitungLuas(a, b) * tinggi;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Balok ke-" + i + " ---");
            System.out.print("Masukkan panjang: ");
            int p = sc.nextInt();
            System.out.print("Masukkan lebar: ");
            int l = sc.nextInt();
            System.out.print("Masukkan tinggi: ");
            int t = sc.nextInt();

            System.out.println("Luas permukaan balok ke-" + i + " adalah " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume balok ke-" + i + " adalah " + hitungVolume(t, p, l));
        }

        sc.close();
    }
}