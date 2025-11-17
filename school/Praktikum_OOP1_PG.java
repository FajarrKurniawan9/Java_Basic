
// import java.util.ArrayList;
import java.util.Scanner;

public class Praktikum_OOP1_PG {
    public static void main(String[] args) {
        // Rekadua member = new Rekadua();
        Scanner input = new Scanner(System.in);
        int serangan = 0;
        // ArrayList list = new ArrayList();

        karakter char1 = new karakter();
        char1.setName("Jaki Cilok");
        System.out.println("Nama Karakter 1 : " + char1.getName());
        karakter char2 = new karakter();
        char2.setName("Raka Genteng");
        System.out.println("Nama Karakter 2 : " + char2.getName());

        System.out.println();
        // for (int i = 0; i < member.name.length; i++) {
        // System.out.println(member.name[i]);
        // }
        System.out.println();
        karakter element1 = new karakter();
        element1.setElement("Kegelapan");
        System.out.println("Nama Element 1 : " + element1.getElement());

        // char1.setPoint(-50);
        System.out.print("Serang Karaktermu : ");
        serangan = input.nextInt();
        char1.setPoint(serangan);
        System.out.println("Point Karakter 1 : " + char1.getPoint());

        input.close();
    }

}

class karakter {
    private String name = "";
    private int point = 100;

    public void setName(String ValueName) {
        this.name = ValueName;
    }

    public String getName() {
        return name;
    }

    private String element = "";

    public void setElement(String ValueElement) {
        this.element = ValueElement;
    }

    public String getElement() {
        return element;
    }

    void setPoint(int i) {
        this.point -= i;
    }

    int getPoint() {
        return point;
    }
};

class Rekadua {
    // ArrayList list = new ArrayList();
    String name[] = { "Jaki Cell", "Raka Genteng",
            "Tristan Recing", "Caraka Pilok", "Raka Pulsa", };
}