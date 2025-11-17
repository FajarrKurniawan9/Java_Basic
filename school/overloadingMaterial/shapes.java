package overloadingMaterial;

public class shapes {
    double luas;
    double a = 0.5;

    void luas (double panjang, double lebar){
        luas = panjang*lebar;
        System.out.println("The first result : " + luas);
    }

    void luas (int panjang, int lebar, int a){
        luas = panjang*lebar*a;
        System.out.println("The Second result : " + luas);
    }
}
