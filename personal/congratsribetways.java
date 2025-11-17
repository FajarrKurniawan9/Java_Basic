package personal;

import java.util.*;

public class congratsribetways {
    ;
    public static void main(String[] args) {
        absence();
        // ArrayList();
    }
    // public static void ArrayList() {
    // Scanner input = new Scanner(System.in);
    // ArrayList Absence = new ArrayList();
    // int absenceSize = 0;
    // System.out.print("Masukkan Jumlah Anak dikelasmu : ");
    // absenceSize = input.nextInt();
    // for (int i = 0; i < absenceSize; i++) {
    // Absence.add(i + 1);
    // }
    // System.out.println(Absence.size());
    // for (int i = 0; i < Absence.size(); i++) {
    // System.out.println(Absence.get(i));
    // }
    // input.close();
    // }

    public static void absence() {
        Random r = new Random();
        Scanner input = new Scanner(System.in);
        ArrayList<String> name = new ArrayList();
        ArrayList<String> massages = new ArrayList();

        int absence;
        String answer;
        name.add("April");
        name.add("Adit");
        name.add("Pram");
        name.add("Aesar");
        name.add("Agnes");
        name.add("Fikri");
        name.add("Bening");
        name.add("Bilal");
        name.add("Furqon");
        name.add("Caraka");
        name.add("Danendra");
        name.add("Dhamay");
        name.add("Fahim");
        name.add("Fahmi");
        name.add("Fahry");
        name.add("Faith");
        name.add("Farizcha");
        name.add("Kirana");
        name.add("Kuntum");
        name.add("Malikah");
        name.add("Ina");
        name.add("Rafa");
        name.add("Jaki");
        name.add("Fajar");
        name.add("Haikal");
        name.add("Raka");
        name.add("Taufiq");
        name.add("Tristan");
        name.add("Ari");
        name.add("Pradipta");
        name.add("Shandy");
        name.add("Styven");
        name.add("Ulil");
        name.add("Vincent");
        name.add("Yushan");

        boolean repeat = true;
        while (repeat) {
            System.out.println("Hellooo Mrs Niaa!!");
            System.out.println("There's a messages from us for Teacher day!!");
            System.out.print("Enter an Number (1 - 35): ");
            absence = input.nextInt();
            // int absenceName = r.(name.size());
            switch (absence) {
                case 1:
                    System.out.println("Message From Caraka");
                    System.out.println("Thanks for everything Mrs Niaa!!!");
                    break;
                case 2:
                    System.out.println("Message From Faith");
                    System.out.println("The most of the most teacher, hehe :D!");
                    break;
                case 3:
                    System.out.println("Message From Jaki");
                    System.out.println("I dunno what im goin to say, Mrs :>");
                    break;

                case 4:
                    System.out.println();

                default:
                    System.out.println("Absence's Not Available / Massage's Not Available Yet");
                    break;
            }
            System.out.print("Wanna see another massages ?? [Yes/No] : ");
            answer = input.next();
            if (answer.equalsIgnoreCase("yes")) {
                System.out.println("Okay, as your desire Sir/Miss");
            } else if (answer.equalsIgnoreCase("no")) {
                System.out.println("Okay, program stopped!");
                repeat = false;
            } else {
                System.out.println("Input Invalid, the program forced to stop!");
                repeat = false;
            }

        }

        input.close();
    }

    // public static void output() {
    // ArrayList absence = new ArrayList();
    // Random n1 = new Random();
    // int number = n1.nextInt(Absence.size());
    // }

    // public static void nameMaker(){

    // }
}
