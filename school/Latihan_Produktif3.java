public class Latihan_Produktif3 {
    public static void main(String[] args) {
        int varRPL;
        varRPL = 90;
        varRPL %= 50;
        System.out.println("Hasil dari Modulus : " + varRPL);
        varRPL *= 4;
        System.out.println("Hasil dari Perkalian : " + varRPL);
        varRPL /= 8;
        System.out.println("Hasil dari Pembagian: " + varRPL);

        boolean varBanding;
        varBanding = varRPL == 10;
        System.out.println("Apakah varRPL sama dengan 10? " + varBanding);
        varBanding = varRPL != 10;
        System.out.println("Apakah var RPL tidak sama dengan 10? " + varBanding);
        varBanding = varRPL >= 20;
        System.out.println("Apakah varRPL lebih dari sama dengan 20? " + varBanding);
        varBanding = varRPL > 20;
        System.out.println("Apakah varRPL lebih dari 20? " + varBanding);

        double varTKJ;
        varTKJ = 498;
        varTKJ *= 8;
        System.out.println("Hasil dari Perkalian : " + varTKJ);
        varTKJ %= 100;
        System.out.println("Hasil dari Modulus : " + varTKJ);
        varTKJ /= 10;
        System.out.println("Hasil dari Bagi : " + varTKJ);
        varTKJ += 0;
        System.out.println("Hasil dari Pertambahan : " + varTKJ);
        String varBanding1;
        String varBanding2;
        varBanding1 = "Salah";
        varBanding2 = "Benar";
        if (varTKJ >= 11) {
            System.out.println("Apakah varTKJ lebih dari sama dengan 10? " + varBanding2);
        } else if (varTKJ <= 9) {
            System.out.println("Apakah varTKJ lebih dari sama dengan 10? " + varBanding1);
        } else {
            System.out.println("Kosong");
        }
    }
}
