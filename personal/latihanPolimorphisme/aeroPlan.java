package personal.latihanPolimorphisme;

public class aeroPlan extends vehicle {

    @Override
    public void fuel() {
        System.out.println("Fuels");
    }

    public void walk() {
        System.out.println("AeroPlan Flying");
    }

    public static void main(String[] args) {
        aeroPlan garuda = new aeroPlan();
        garuda.function();
        garuda.fuel();
        garuda.walk();
    }
}
