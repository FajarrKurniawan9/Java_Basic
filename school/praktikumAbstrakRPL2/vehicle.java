package praktikumAbstrakRPL2;

public abstract class vehicle {
    public void function() {
        System.out.println("Tools transportation");
    }

    public void fuel() {
        System.out.println("Fuels");
    }

    public abstract void walk();
    public abstract void manuver();
}
