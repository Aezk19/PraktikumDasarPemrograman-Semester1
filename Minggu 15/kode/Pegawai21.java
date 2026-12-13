import java.util.Scanner;

public class Pegawai21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        int[][] jamKerja = new int[jumlahPegawai][5];
        String[] nama = new String[jumlahPegawai];
        int[] totalHari = new int[5];

        for (int p = 0; p < jumlahPegawai; p++) {
            System.out.print("Masukkan nama: ");
            nama[p] = sc.nextLine();
            int totalJam = 0;

            for (int h = 0; h < 5; h++) {
                int jam = 0;
                while (true) {
                    System.out.print("Masukkan jam kerja hari ke-" + (h + 1) + ": ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Input tidak valid!");
                    } else {
                        break;
                    }
                }
                jamKerja[p][h] = jam;
                totalJam += jam;
                totalHari[h] += jam;
            }
            sc.nextLine();

            System.out.println("Total jam kerja: " + totalJam);
            int jamMaksimal = cariJamMaksimal(jamKerja[p]);
            String status = tentukanStatusLembur(totalJam);
            System.out.println("Jam kerja maksimal: " + jamMaksimal);
            System.out.println("Status lembur: " + status);
        }

        // Cetak total jam kerja tiap hari
        for (int h = 0; h < 5; h++) {
            System.out.println("Total jam kerja hari ke-" + (h + 1) + ": " + totalHari[h]);
        }

        // Cetak hari dengan total jam kerja tertinggi
        int maks = totalHari[0];
        int idxMaks = 0;
        for (int i = 1; i < totalHari.length; i++) {
            if (totalHari[i] > maks) {
                maks = totalHari[i];
                idxMaks = i;
            }
        }
        System.out.println("Jam kerja maksimal dari seluruh pegawai: " + maks + ", pada hari ke-" + (idxMaks + 1));

        sc.close();
    }

    static int cariJamMaksimal(int[] jamKerjaPegawai) {
        int maks = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > maks) {
                maks = jamKerjaPegawai[i];
            }
        }
        return maks;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

}
