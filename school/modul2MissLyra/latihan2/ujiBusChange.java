package modul2MissLyra.latihan2;

public class ujiBusChange {
    public static void main(String[] args) {
        // TODO code application logic here
        busChange busMini = new busChange(10);
        busMini.cetak();

        busMini.plusPenumpang(3);
        busMini.cetak();

        busMini.plusPenumpang(1);
        busMini.cetak();

        busMini.plusPenumpang(1);
        busMini.cetak();

    }

}
