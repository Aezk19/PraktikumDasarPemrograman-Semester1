public class Bioskop21 {
    public static void main(String[] args) {

        String[][] penonton = new String[4][2];
        
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        //System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        //System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        //System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        //System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);
        //System.out.println(penonton.length);
        //System.out.println(penonton[0].length);
        //System.out.println(penonton[1].length);
        //System.out.println(penonton[2].length);
        //System.out.println(penonton[3].length);

        //for (int i = 0; i < penonton.length; i++) {
        //    for (int j = 0; j < penonton[i].length; j++) {
        //        System.out.printf("%s", penonton[i][j] + "\t");
        //    }
        //    System.out.println();
        //}

        //for (String[] barisPenonton : penonton) {
        //    for (String namaPenonton : barisPenonton) {
        //        System.out.print(namaPenonton + "\t");
        //    }
        //    System.out.println();
        //}

        //for (int i = 0; i < penonton[3].length; i++) {
        //    System.out.printf("%s", penonton[3][i] + "\t");
        //}

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }
    }
}