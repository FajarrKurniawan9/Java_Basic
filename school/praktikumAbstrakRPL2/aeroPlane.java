package praktikumAbstrakRPL2;

public class aeroPlane extends vehicle {

    // @Override
    public void manuver() {
        System.out.println("Ngeleang");
    }

    public void walk() {
        System.out.println("AeroPlan Flying");
    }

    public static void main(String[] args) {
        aeroPlane garuda = new aeroPlane();
        garuda.function();
        garuda.fuel();
        garuda.walk();
        garuda.manuver();
    }
}
