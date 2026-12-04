import java.util.Scanner;

public class ArrayPengelolaNilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt(); 
        double[] nilai = new double [jumlahMahasiswa];

        double total= 0;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            do {
                System.out.print("Masukkan nilai mahasiswa ke-"+ (i + 1) +" (0-100): ");
                nilai[i] = sc.nextDouble();
                if (nilai[i] < 0 || nilai[i] > 100) {
                    System.out.println("Input nilai tidak valid, input ulang");
                }
            } while (nilai[i] < 0 || nilai[i] > 100);
            total += nilai[i];
        }
        System.out.println("Total nilai: " + total);
        
        double rata2 = total/jumlahMahasiswa;

        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("Nilai mahasiswa ke-" + (i+1) + ": " + nilai[i]);
        }

        System.out.println("Rata-rata kelas: " + rata2);

        double tertinggi = nilai[0];
        double terendah = nilai[0];
        for (int i = 1; i < jumlahMahasiswa; i++) {
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            } 
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        String predikat;
        if (rata2 >= 85) {
            predikat = "SANGAT BAIK";
        } else if (rata2 >= 70) {
            predikat = "BAIK";
        } else {
            predikat = "PERLU PENDAMPINGAN";
        }

        System.out.println("Predikat kelas: " + predikat);
    }
}
