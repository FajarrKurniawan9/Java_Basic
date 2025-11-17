package overridingMaterial;

public class square {
    float sisi;

    public void luas() {
        float luas = sisi * sisi;
        System.out.println("Luas persegi : " + luas);
    }

    public void keliling() {
        float keliling = 4 * sisi;
        System.out.println("Keliling persegi : " + keliling);
    }
}
