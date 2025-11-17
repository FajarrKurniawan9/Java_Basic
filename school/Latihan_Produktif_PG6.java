public class Latihan_Produktif_PG6 {
    public static void main(String[] args) {
        String[] nama = { "Fajar", "Raka", "Fahry", "Haikal", "Tristan", "Dipta",
                "Sumbul", "Mermudi", "Hermin",
                "Markisa" };
        int[] nilaiRPL = { 10, 20, 30, 35, 40, 50, 60, 70, 80, 90, 100 };

        for (int i = 0; i <= nilaiRPL.length; i++) {
            if (i == 2) {
                i++;
            } else {
            }
            System.out.println("Teman ke " + i + " adalah " + nama[i]);
            System.out.println("Nilai " + nama[i] + " adalah " + nilaiRPL[i]);
            System.out.println();

        }
    }

}
