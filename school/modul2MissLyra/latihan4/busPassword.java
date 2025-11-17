package modul2MissLyra.latihan4;

// import java.util.*;

public class busPassword {
    // private int password ;
    private double maxpenumpang, counter, penumpang, getTotalWeight;

    // konstruktor
    public busPassword(int maxpenumpang) {
        this.maxpenumpang = maxpenumpang;
        penumpang = 0;
        // weight = 0;
    }

    // method mutator
    public void pluspenumpang(int penumpang, int weight) {
        double temp;
        temp = this.penumpang + penumpang;
        if (temp >= maxpenumpang) {
            System.out.println("Overload penumpang");
        } else {
            this.penumpang = temp;
        }
        getTotalWeight += weight;
        counter++;
    }

    public void getPassword(int password) {
        if (password == 90) {
            System.out.println("password benar");
        } else {
            System.out.println("pass salah");
        }
    }

    public void cetak() {
        System.out.println("Penumpang sekarang = " + penumpang);
        System.out.println("penumpang seharusnya adalah =" + maxpenumpang);
    }

    public double getAverage() {
        return penumpang / counter;
    }

    // public void getAverageWeight() {
    //     Scanner input = new Scanner(System.in);
    //     float plusWeight = 0;
    //     for (int i = 0; i < penumpang; i++) {
    //         System.out.print("Berapa berat penumpang ke " + i + " ? ");
    //         plusWeight = +input.nextFloat();

    //     }
    //     float getTotalWeight = plusWeight;
    //     System.out.println("Total berat badan penumpang saat ini adalah : " + getTotalWeight);

    //     // float getTotalWeight = totalWeight;
    //     input.close();
    // }
    public double totalAverageWeight(){
        return getTotalWeight / penumpang;
    }
}
