import java.util.Scanner;

public class Pegawai21 {

    public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Masukkan jumlah pegawai: ");
		int jumlahPegawai = sc.nextInt();
		sc.nextLine();
		
		int[][] jamKerja = new int [jumlahPegawai][5];
		String[] nama = new String [jumlahPegawai];
		int[] totalHari = new int [5];	
		
		for (int p = 0; p < jumlahPegawai; p++) {
			System.out.println("Masukkan nama: ");
			nama[p] = sc.nextLine();
			int totalJam = 0;
			for (int h = 0; h < 5; h++) {
				int jam = 0;
				while (true) {
					System.out.println("Masukkan jam kerja hari ke-" + (h+1) + ": ");
					jam = sc.nextInt();
					if (jam < 0 || jam > 12) {
						System.out.println("Jam kerja tidak valid, input ulang");
					} else {
						break;
					}
				}
				jamKerja[p][h] = jam;
				totalJam += jam;
				totalHari[h] += jam;
			}
		}	
    }
}