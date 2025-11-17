package modul2MissLyra.latihan4;

public class ujiBusPassword {
    public static void main(String[] args) {
        // TODO code application logic here
        busPassword busMini = new busPassword(10);
        busMini.getPassword(40);
        busMini.getPassword(90);
        busMini.cetak();

        busMini.pluspenumpang(1, 90);
        // busMini.getAverageWeight();

        busMini.cetak();

        busMini.pluspenumpang(1, 120);
        // busMini.getAverageWeight();

        busMini.cetak();

        busMini.pluspenumpang(1, 150);
        // busMini.getAverageWeight();

        busMini.cetak();

        double average = busMini.getAverage();
        System.out.println("Total rata-rata: " + average);

        double averageWeight = busMini.totalAverageWeight();
        System.out.println("Total rata-rata berat: " + averageWeight);
    }

}
