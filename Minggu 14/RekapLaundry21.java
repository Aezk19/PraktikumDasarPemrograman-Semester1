public class RekapLaundry21 {
    public static void main (String[] args) {
        int[][] laundry = new int[4][];
		String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express "};
		int[] harga = {6000,8000,5000,12000};
		String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
		
        data(laundry); //input data laundry
        tampilkanData(laundry, layanan, harga, hari); //menampilkan data
		System.out.println("----- TOTAL BERAT PER LAYANAN -----");
        System.out.println("Total layanan cuci kering\t: " + totalPerLayanan(laundry, 0)); //Menghitung total layanan cuci kering
        System.out.println("Total layanan Cuci Setrika\t: " + totalPerLayanan(laundry, 1)); //Menghitung total layanan cuci setrika
        System.out.println("Total layanan Setrika Saja\t: " + totalPerLayanan(laundry,2)); //Menghitung total layanan setrika saja
        System.out.println("Total layanan Express\t\t: " + totalPerLayanan(laundry,3)); //Menghitung total layanan express
		System.out.println("----- LAYANAN DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
		tampilkanPalingBerat(laundry, layanan);
		System.out.println("----- HARI DENGAN TOTAL BERAT CUCIAN TERTINGGI -----");
		System.out.println("Hari tersibuk\t: " + hari[hariTersibuk(laundry)]);
		System.out.println("----- RINGKASAN PENDAPATAN -----");
		tampilakanPendapatan(laundry,layanan,harga);
	}

    static void data(int[][] x) {
        x[0] = new int[]{12, 15, 10, 18, 20, 25};
        x[1] = new int[]{20, 18, 22, 15, 30, 35};
        x[2] = new int[]{8, 5, 10, 7, 6, 12};
        x[3] = new int[]{3, 6, 2, 5, 8, 10};
    }

    static void tampilkanData(int[][] x, String[] l, int[] h, String[] hari) {
		System.out.print("Layanan\t\t\tHarga\t");
		for (int i = 0; i < hari.length; i++) {
			System.out.print(hari[i] + "\t");
		}
		System.out.println();
        for (int i = 0; i < x.length; i++) {
            System.out.print(l[i] + "\t\t");
            System.out.print(h[i] + "\t");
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
			int total = 0;
			for (int j = 0; j < x[i].length; j++) {
				total += x[i][j];
			}
			if (total > palingBerat) {
				palingBerat = total;
				layananTertinggi = i;
			}
		}
		System.out.println("Layanan dengan total berat cucian tertinggi\t: " + l[layananTertinggi]);
		System.out.println("Berat layanan tertinggi\t\t\t\t: " + palingBerat);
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
	
	static void tampilakanPendapatan (int[][] x,String[] l,int[] h) {
		int pendapatan;
		int totalPendapatan = 0;
		
		for (int i = 0; i < x.length; i++) {
			pendapatan = 0;
			for (int j = 0; j < x[i].length; j++) {
				pendapatan += x[i][j] * h[i];
				totalPendapatan += x[i][j] * h[i];
			}
			System.out.println("Pendapatan " + l[i] + "\t: " + pendapatan);
		}
		System.out.println("Total seluruh pendapatan: " + totalPendapatan);
	}
}
