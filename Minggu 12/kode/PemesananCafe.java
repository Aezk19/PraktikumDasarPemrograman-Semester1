import java.util.Arrays;
import java.util.Scanner;

public class PemesananCafe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Inisialisasi Array
        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000}; 
        String[] menuPesan;
        int[] hargaPesan;
        int[] jumlahPesan;
        boolean keluar = false;

        //Input kode fitur
        do {
            System.out.println("========== Daftar Fitur ==========");
            System.out.println("1. Pencarian Menu\n2. Pemesanan\n0. Keluar");
            System.out.print("Masukkan kode fitur: ");
            byte kode = sc.nextByte();
            sc.nextLine();

            //Blok switch case
            String konfirmasi;
            switch (kode) {
                case 1: // pencarian menu
                        System.out.println("============ Pencarian harga menu =============");
                        do {
                            System.out.print("Masukkan nama menu " + Arrays.toString(menu) + ": ");
                            String cariMenu = sc.nextLine();
                            //Pengulangan pencarian
                            boolean sesuai = false;
                            for (int i = 0; i < menu.length; i++) {
                                if (menu[i].equalsIgnoreCase(cariMenu)) {
                                    System.out.println(menu[i] + ": " + harga[i]);
                                    sesuai = true;
                                    break;
                                }
                            }
                            if (!sesuai) {
                                System.out.println("Menu tidak ada");
                            }

                            //Validasi apakah ingin mencari lagi
                            System.out.print("Apakah ingin mencari lagi (Y/T): ");
                            konfirmasi = sc.nextLine();

                        } while (konfirmasi.equalsIgnoreCase("y"));

                    break;

                case 2 : // pesanan
                        int total = 0;
                        System.out.println("================== Pemesanan ==================");
                        // Jumlah menu yang ingin dibeli
                        System.out.print("Masukkan jumlah item yang ingin dibeli: ");
                        int item = sc.nextInt();
                        sc.nextLine();
                        System.out.println("----------------------------------------------");
                        
                        menuPesan = new String[item];
                        hargaPesan = new int[item];
                        jumlahPesan = new int[item];

                        for (int i = 0; i < item;) {
                            int jumlah;
                            System.out.print("Item " + (i+1) + ": ");
                            String namaItem = sc.nextLine();

                            int hargaSimpan = 0;
                            boolean sesuai = false;
                            for (int j = 0; j < menu.length; j++) {
                                if (menu[j].equalsIgnoreCase(namaItem)) {
                                    System.out.println("Harga 1 " + menu[j] + ": " + harga[j] );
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

                            System.out.print("Masukkan jumlah pesanan item " + (i+1) + ": ");
                            jumlah = sc.nextInt();
                            sc.nextLine();
                            System.out.println("----------------------------------------------");

                            int hargaPesanan = jumlah*hargaSimpan;
                            total += hargaPesanan;

                            hargaPesan[i] = hargaPesanan; 
                            menuPesan[i] = namaItem;
                            jumlahPesan[i] = jumlah;
                            i++;
                        }
                        System.out.println("============ Struk ==============");
                        for (int i = 0; i < menuPesan.length; i ++) {
                            System.out.println(menuPesan[i] + "\t| Jumlah pesanan: " +  jumlahPesan[i] + "\t| Harga total item: " + hargaPesan[i] );
                        }
                        System.out.println("Total harga\t: " + total);
                        break;

                case 0 :
                    keluar = true;
                    break;
                
                default: 
                    System.out.println("Input tidak valid, masukkan ulang");
                    break;
            }
        } while (!keluar);

        sc.close();
    }
}
