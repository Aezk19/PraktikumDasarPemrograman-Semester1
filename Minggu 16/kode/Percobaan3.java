import java.util.Scanner;

public class Percobaan3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldoAwal, persenLaba;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba per tahun (%): ");
        persenLaba = sc.nextDouble();
        System.out.print("Lama investasi (tahun): ");
        tahun = sc.nextInt();

        System.out.printf("Jumlah saldo setelah %d tahun : %.2f\n", tahun, hitungLaba(saldoAwal, tahun, persenLaba));
        sc.close();
    }

    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persenLaba / 100.0) * hitungLaba(saldo, tahun - 1, persenLaba));
        }
    }
}
