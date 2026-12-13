import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahapan = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskonBertingkat(hargaAwal, tahapan);
        System.out.printf("\nHarga akhir: Rp%.2f\n", hargaAkhir);

        sc.close();
    }

    static double hitungDiskonBertingkat(double harga, int tahap) {
        if (tahap == 0) {
            return harga;
        } else {
            double hargaSebelumnya = hitungDiskonBertingkat(harga, tahap - 1);
            double hargaSetelahDiskon = hargaSebelumnya * 0.9;
            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f\n", tahap, hargaSetelahDiskon);
            return hargaSetelahDiskon;
        }
    }
}
