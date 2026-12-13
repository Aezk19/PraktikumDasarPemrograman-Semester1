import java.util.Scanner;

public class BioskopWithScannerMenu21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int baris, kolom;
        String nama;
        String[][] penonton = new String[4][2];
        byte menu;

        do { 
            System.out.println("===================================");
            System.out.println("1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit");
            System.out.print("Masukkan kode menu: ");
            menu = sc.nextByte();
            sc.nextLine();
            System.out.println("-----------------------------------");

            switch (menu) {

                case 1 :
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();
                    System.out.println("-----------------------------------");

                    if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                        System.out.println("Tidak ada kursi pada baris atau kolom tersebut");
                    } else if (penonton[baris - 1][kolom - 1] == null) {
                        penonton[baris - 1][kolom - 1] = nama;
                    } else {
                        System.out.println("Kursi sudah ditempati");
                        System.out.println("-----------------------------------");
                    }

                    break;
                    
                case 2 :
                    for (String[] barisPenonton : penonton) {
                        for (String namaPenonton : barisPenonton) {
                            if (namaPenonton == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(namaPenonton + "\t");
                            }
                        }
                        System.out.println();
                    }
                    System.out.println("-----------------------------------");

                    break;
                    
                case 3 : 
                    System.out.println("Anda keluar dari menu");
                    System.out.println("===================================");

                    break;

                default:
                    System.out.println("Input tidak valid");
            }

        } while (menu != 3);
        sc.close();
    }
}