
import java.util.Scanner;

public class PemesananCafe1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000}; 
        String[] menuPesan;
        int[] hargaPesan;
        int[] jumlahPesan;

        int total = 0;

        System.out.println("Masukkan jumlah item yang ingin dibeli: ");
        int item = sc.nextInt();
        sc.nextLine();
        menuPesan = new String[item];
        hargaPesan = new int[item];
        jumlahPesan = new int[item];

        for (int i = 0; i < item;) {
            int jumlah = 0;
            System.out.println("Item " + (i+1) + ": ");
            String namaItem = sc.nextLine();

            int hargaSimpan = 0;
            boolean sesuai = false;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(namaItem)) {
                    System.out.println("Harga " + menu[j] + ": " + harga[j] );
                    hargaSimpan = harga[j];
                    namaItem = menu[j];
                    sesuai = true;
                    break;
                }
            }
            if (!sesuai) {
                System.out.println("Menu tidak tersedia, masukkan ulang");
                continue;
            }

            System.out.println("Masukkan jumlah pesanan: ");
            jumlah = sc.nextInt();
            sc.nextLine();

            int hargaPesanan = jumlah*hargaSimpan;
            total += hargaPesanan;

            hargaPesan[i] = hargaPesanan; 
            menuPesan[i] = namaItem;
            jumlahPesan[i] = jumlah;
            i++;
        }

        System.out.println("======== Pesanan =======");
        for (int i = 0; i < menuPesan.length; i ++) {
            System.out.println(menuPesan[i] + "\t| Jumlah pesanan: " +  jumlahPesan[i] + "\t| Harga total item: " + hargaPesan[i] );
        }
        System.out.println("Total harga\t: " + total);
        sc.close();
    }
}
