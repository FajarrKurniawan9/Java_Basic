package exercise;

import java.util.*;

public class javaBasicsQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What is the correct Extensions for Java source code?");
        System.out.println("a) .java\nb) .class\nc) .js\nd) jav");
        System.out.print("Answer:");
        String q1 = input.next();

        System.out.println("Which method is the entry point of a Java program?");
        System.out.println("a) main()\nb) run()\nc) head()\nd) start()");
        System.out.print("Answer:");
        String q2 = input.next();

        System.out.println("What JVM stand for?");
        System.out.println(
                "a) Java Virtual Management\nb) Java Vertical Monitor\nc) Java Virtual Machine\nd) Java Version Modification");
        System.out.print("Answer:");
        String q3 = input.next();

        // if (q1 != "a" && q2 != "a" && q3 != "c") {
        //     System.out.println("Sorry, ur answers are incorrect!");
        // } else {
        //     System.out.println("Nicely done, u passed the first test!!");
        // }
        input.close();
    }
}
