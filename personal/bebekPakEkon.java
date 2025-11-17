package personal;

public class bebekPakEkon {
    public static void main(String[] args) {
        int[][] beli = { { 1, 13 }, { 2, 100 }, { 3, 0 }, { 4, 4 }, { 5, 31 }, { 6, 0 }, { 7, 178 }, { 8, 23 },
                { 9, 1 }, { 10, 13 } };
        int[][] jual = { { 1, 0 }, { 2, 2 }, { 3, 24 }, { 4, 0 }, { 5, 10 }, { 6, 4 }, { 7, 0 }, { 8, 121 }, { 9, 0 },
                { 10, 15 } };
        int total = 0;
        // System.out.println(beli[1][1]);
        for (int i = 0; i < beli.length; i++) {
            total += beli[i][1];
            total -= jual[i][1];
            System.out.println("Jumlah Bebek Pak Ekon Hari- " + (i + 1) + " Adalah " + total);
        }
    }
}
