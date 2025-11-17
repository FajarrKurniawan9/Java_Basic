package modul2MissLyra.latihan2;

public class busChange {
    private int penumpang, maxPenumpang;

    // Constructors
    public busChange(int maxPenumpang) {
        this.maxPenumpang = maxPenumpang;
        this.penumpang = 0;
    }

    // Method Mutator
    public void plusPenumpang(int penumpang) {
        int temp;
        temp = this.penumpang + penumpang;
        if (temp >= maxPenumpang) {
            System.out.println("Penumpang Overload");
        } else {
            this.penumpang = temp;
        }
    }
    public void cetak() {
        System.out.println("Penumpang sekarang = " + penumpang);
        System.out.println("penumpang seharusnya adalah =" + maxPenumpang);
    }

}
