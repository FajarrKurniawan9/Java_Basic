package praktikumInterfaceRPL2;

public class coballah {
    public static void main(String[] args) {
        line coba = new line(2.5, 7, 8, 3);
        line pertama = new line(3, 4, 5, 6);
        coba.getLength();
        // coba.isGreater(coba, pertama);
        // System.out.println(coba.isGreater(coba, pertama));
        System.out.println("Line 2 : " + coba.getLength());
        System.out.println("Line 1 : " + pertama.getLength());
        System.out.println("Perbandingan line 1 > 2 " + coba.isGreater(coba, pertama));
        System.out.println("Perbandingan line 1 < 2 " + coba.isLess(coba, pertama));
        System.out.println("Perbandingan line 1 == 2 " + coba.isEquale(coba, pertama));
        System.out.println("Perbandingan line 1 > 2 " + coba.isGreater(pertama, coba));
    }
}
