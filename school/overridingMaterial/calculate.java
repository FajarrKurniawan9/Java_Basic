package overridingMaterial;

public class calculate {
    public static void main(String[] args) {
        shapes shape = new shapes();

        square square = new square();
        square.sisi = 8;

        rectangle rectangle = new rectangle();
        rectangle.lebar = 11;
        rectangle.panjang = 2;

        shape.luas();
        shape.keliling();

        square.luas();
        square.keliling();

        rectangle.luas();
        rectangle.keliling();
    }
}
