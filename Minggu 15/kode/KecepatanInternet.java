import java.util.Scanner;

public class KecepatanInternet {

    public static void main(String[] args){
		Scanner sc = new Scanner (System.in);
		double[] hasilTes = new double[5];
		int gagal = 0;
		
		for (int i = 0; i < hasilTes.length; i++) {
			System.out.print("Masukkan kecepatan ke-" + (i + 1) + " (Mbps): ");
			hasilTes[i] = sc.nextDouble();
			if (hasilTes[i] == 0) {
				gagal++;
			}
		}
		
		System.out.println("Hasil tes gagal(0): " + gagal);
		double rataRata = hitungRataRata(hasilTes, gagal);
		System.out.println("Rata-rata: " + rataRata);
		String status = tampilkanStatus(rataRata);
		System.out.println("Status: " + status);
		
    }
	
	public static double hitungRataRata (double[] hasilTes, int gagal) {
		
		double total = 0;
		int berhasil = hasilTes.length - gagal;
			
		for (double nilai : hasilTes) {
			total += nilai;
		}
		
		if (berhasil == 0) {
			return 0;
		}
		return total / berhasil;
	}
	
	public static String tampilkanStatus (double rataRata) {
		String status;
		if (rataRata >= 20) {
			status = "LAYAK";
		} else {
			status = "TIDAK LAYAK";
		}
		return status;
	}
}