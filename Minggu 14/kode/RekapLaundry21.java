import java.util.Scanner;

public class RekapLaundry21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] laundry = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        inputData(laundry, layanan, hari, sc);
        tampilkanData(laundry, layanan, harga, hari);

        System.out.println("----- TOTAL BERAT PER LAYANAN -----");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total layanan " + layanan[i] + "\t: " + totalPerLayanan(laundry, i) + " kg");
        }

        System.out.println("----- LAYANAN DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
        tampilkanPalingBerat(laundry, layanan);

        System.out.println("----- HARI DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
        System.out.println("Hari tersibuk\t: " + hari[hariTersibuk(laundry)]);

        System.out.println("----- RINGKASAN PENDAPATAN -----");
        tampilkanPendapatan(laundry, layanan, harga);

        sc.close();
    }

    static void inputData(int[][] x, String[] l, String[] hari, Scanner sc) {
        System.out.println("----- INPUT BERAT CUCIAN (KG) -----");
        for (int i = 0; i < x.length; i++) {
            System.out.println("Layanan: " + l[i]);
            for (int j = 0; j < x[i].length; j++) {
                System.out.print("  Berat hari " + hari[j] + " (kg): ");
                x[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilkanData(int[][] x, String[] l, int[] h, String[] hari) {
        System.out.print("\nLayanan\t\tHarga\t");
        for (int i = 0; i < hari.length; i++) {
            System.out.print(hari[i] + "\t");
        }
        System.out.println();
        for (int i = 0; i < x.length; i++) {
            System.out.print(l[i] + "\t\t" + h[i] + "\t");
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilkanPalingBerat(int[][] x, String[] l) {
        int palingBerat = -1;
        int layananTertinggi = 0;

        for (int i = 0; i < x.length; i++) {
            int total = totalPerLayanan(x, i);
            if (total > palingBerat) {
                palingBerat = total;
                layananTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat cucian tertinggi\t: " + l[layananTertinggi]);
        System.out.println("Berat layanan tertinggi\t\t\t\t: " + palingBerat + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int palingBerat = -1;
        int hariTertinggi = 0;

        for (int i = 0; i < data[0].length; i++) {
            int total = 0;
            for (int j = 0; j < data.length; j++) {
                total += data[j][i];
            }
            if (total > palingBerat) {
                palingBerat = total;
                hariTertinggi = i;
            }
        }
        return hariTertinggi;
    }

    static void tampilkanPendapatan(int[][] x, String[] l, int[] h) {
        int totalPendapatan = 0;

        for (int i = 0; i < x.length; i++) {
            int pendapatan = totalPerLayanan(x, i) * h[i];
            totalPendapatan += pendapatan;
            System.out.println("Pendapatan " + l[i] + "\t: Rp " + pendapatan);
        }
        System.out.println("Total seluruh pendapatan: Rp " + totalPendapatan);
    }
}