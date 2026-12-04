import java.util.Scanner;

public class BankSampah21 {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("----- Input Jumlah Nasabah -----");
		System.out.print("Masukkan jumlah nasabah: ");
		int jumlahNasabah = sc.nextInt();
		
		double[] setoran = inputSetoran(jumlahNasabah);
		System.out.println("----- Rekap Berat Setoran Nasabah -----");
		tampilkanSetoran(setoran);
		System.out.println("Total setoran seluruh nasabah: " + totalSetoran(setoran) + " kg");
		System.out.println("----- Rekap Saldo Nasabah -----");
		for (int i = 0; i < setoran.length; i++) {
			double saldo = hitungSaldo(setoran[i],3000);
			System.out.println("Saldo nasabah " + (i + 1) + ": Rp " + saldo);
		}
		System.out.println("Nasabah dengan setoran terbesar: Nasabah " + nasabahTerbanyak(setoran));
	}
	
	static double[] inputSetoran(int n) {
		double[] beratSetoran = new double[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Masukkan berat setoran nasabah " + (i + 1) + "(kg): ");
			beratSetoran[i] = sc.nextDouble();
		}
		return beratSetoran;
	}
	
	static void tampilkanSetoran (double[] s) {
		for (int i = 0; i < s.length; i++) {
			System.out.println("Berat setoran nasabah " + (i + 1) + ": " + s[i] + " kg");
		}
	}
	
	static double totalSetoran (double[] s) {
		double total = 0;
		for (int i = 0; i < s.length; i++) {
			total += s[i];
		}
		return total;
	}
	
	static double hitungSaldo(double b, int h) {
		return b * h;
	}
	
	static int nasabahTerbanyak (double[] s) {
		double terbesar = s[0];
		int idxTerbesar = 0;
		for (int i = 1; i < s.length; i++) {
			if (s[i] > terbesar) {
				terbesar = s[i];
				idxTerbesar = (i + 1);
			}
		}
		return idxTerbesar;
	}
}
