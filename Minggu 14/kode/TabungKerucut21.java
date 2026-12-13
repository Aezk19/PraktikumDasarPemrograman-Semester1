
import java.util.Scanner;

public class TabungKerucut21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        byte kode;
        do {
            System.out.println("=============================================");
            System.out.println("1. Perhitungan luas lingkaran\n2. Perhitungan volume tabung\n3. Perhitungan luas permukaan tabung\n4. Perhitungan Volume kerucut\n0. Keluar dari program");
            System.out.print("Masukkan kode menu pilihan: ");
            kode = sc.nextByte();
            System.out.println("---------------------------------------------");
            
            double r, t;
            switch (kode) {
                case 1 :
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();

                    System.out.printf("Luas lingkaran \t= %.2f\n", luasLingkaran(r));
                    System.out.println("---------------------------------------------");
                    break;

                case 2 : 
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Volume tabung \t= %.2f\n", volumeTabung(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 3 :
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Luas permukaan tabung \t= %.2f\n", luasPermukaanTabung(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 4:
                    System.out.print("Masukkan jari-jari lingkaran: ");
                    r = sc.nextDouble();
                    System.out.print("Masukkan tinggi tabung: ");
                    t = sc.nextDouble();

                    System.out.printf("Volume kerucut \t= %.2f\n", volumeKerucut(r, t));
                    System.out.println("---------------------------------------------");
                    break;

                case 0 :
                    System.out.println("Program berhenti");
                    System.out.println("=============================================");
                    break;

                default:
                    System.out.println("Input tidak valid");
                    System.out.println("---------------------------------------------");
            }
        } while (kode != 0);
        sc.close();
    }

    static double luasLingkaran (double r) {
        double luasLingkaran = 3.14 * r * r;
        return luasLingkaran;
    }

    static double volumeTabung(double r, double t) {
        double volT = luasLingkaran(r) * t;
        return volT;
    }

    static double luasPermukaanTabung (double r, double t) {
        double luasTabung = (2 * luasLingkaran(r)) + (2 * 3.14 * r * t);
        return luasTabung;
    }

    static double volumeKerucut (double r, double t) {
        double volK = volumeTabung(r, t) / (double)3;
        return volK;
    }

}
