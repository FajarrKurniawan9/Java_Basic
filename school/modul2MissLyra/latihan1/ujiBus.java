package modul2MissLyra.latihan1;

public class ujiBus {
        public static void main(String[] args) {
            // TODO code application logic here
            bus busMini = new bus();
            busMini.penumpang = 5;
            busMini.maxpenumpang = 5;
            busMini.cetak();

            busMini.penumpang = busMini.penumpang + 5;
            busMini.cetak();

            busMini.penumpang = busMini.penumpang - 2;
            busMini.cetak();

            busMini.penumpang = busMini.penumpang + 8;
            busMini.cetak();

        
    }

}

