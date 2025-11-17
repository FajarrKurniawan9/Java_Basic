package personal;

import java.util.*;

public class missLyraTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean loop = true;

        // ArrayList<String> nameList = new ArrayList<String>();
        // ArrayList<String> messageList = new ArrayList<String>();
        while (loop) {
            String jawaban1;
            int jawaban2 = 0;
            System.out.println(
                    "Choose one of the list to run the program [Moklet Edition] :\n 0.Exit\n 1.Event\n 2.Uniform");
            jawaban2 = input.nextInt();
            if (jawaban2 == 0) {
                loop = false;
                System.out.println("Program is stopped");
                break;
            } else if (jawaban2 == 1) {
                String monthNum;
                int year;
                System.out.println("Which years d'you wanna see? ");
                year = input.nextInt();
                if (year == 2024) {
                    boolean repeat = true;
                    String repitition;
                    while (repeat) {
                        System.out.println("Which month ? [Number]");
                        monthNum = input.next();
                        switch (monthNum) {
                            case "1":
                                january();
                                break;
                            case "2":
                                february();
                                break;
                            case "3":
                                march();
                                break;
                            case "4":
                                april();
                                break;
                            case "5":
                                may();
                                break;
                            case "6":
                                june();
                                break;
                            case "7":
                                july();
                                break;
                            case "8":
                                august();
                                break;
                            case "9":
                                september();
                                break;
                            case "10":
                                october();
                                break;
                            case "11":
                                november();
                                break;
                            case "12":
                                december();
                                break;

                            default:
                                System.out.println("System Error: Unknown month");
                                break;
                        }
                        System.out.println("Wanna see another month? [Yes/No]");
                        repitition = input.next();
                        if (repitition.equalsIgnoreCase("Yes")) {
                            repeat = true;
                        } else if (repitition.equalsIgnoreCase("No")) {
                            repeat = false;
                            break;
                            // return false;
                        } else {
                            System.out.println("Command Invalid, Force stop the program!!");
                            repeat = false;
                        }
                    }
                } else if (year < 2024) {
                    System.out.println("Data is not available yet");
                } else {
                    System.out.println("Year is not available");
                }

            } else if (jawaban2 == 2) {
                scheduleUniform();
            } else {
                System.out.println("Input Invalid, program is stopped");
                loop = false;
            }
            if (loop) {
                System.out.println("Wanna choose the other number to run the program ? [Yes/No] : ");
                input.nextLine();
                jawaban1 = input.nextLine();
                if (jawaban1.equalsIgnoreCase("Yes")) {
                    loop = true;
                } else {
                    System.out.println("Program is stopped");
                    loop = false;
                }
                input.close();
            }

        }
        input.close();
    }

    // public static boolean event() {
    // Scanner input = new Scanner(System.in);
    // // ArrayList<String> monthNumList = new ArrayList<String>();
    // // Random rand = new Random();
    // String monthNum;
    // int year;
    // System.out.println("Which years d'you wanna see? ");
    // year = input.nextInt();
    // if (year == 2024) {
    // boolean repeat = true;
    // String repitition;
    // while (repeat) {
    // System.out.println("Which month ? [Number]");
    // monthNum = input.next();
    // switch (monthNum) {
    // case "1":
    // january();
    // break;
    // case "2":
    // february();
    // break;
    // case "3":
    // march();
    // break;
    // case "4":
    // april();
    // break;
    // case "5":
    // may();
    // break;
    // case "6":
    // june();
    // break;
    // case "7":
    // july();
    // break;
    // case "8":
    // august();
    // break;
    // case "9":
    // september();
    // break;
    // case "10":
    // october();
    // break;
    // case "11":
    // november();
    // break;
    // case "12":
    // december();
    // break;

    // default:
    // System.out.println("System Error: Unknown month");
    // break;
    // }
    // System.out.println("Wanna see another month? [Yes/No]");
    // repitition = input.next();
    // if (repitition.equalsIgnoreCase("Yes")) {
    // repeat = true;
    // } else if (repitition.equalsIgnoreCase("No")) {
    // repeat = false;
    // return false;
    // } else {
    // System.out.println("Command Invalid, Force stop the program!!");
    // repeat = false;
    // }
    // }
    // } else if (year < 2024) {
    // System.out.println("Data is not available yet");
    // } else {
    // System.out.println("Year is not available");
    // }

    // // input.close();
    // return true;
    // }

    // Schedule

    public static void scheduleUniform() {
        Scanner input = new Scanner(System.in);
        String grade;
        System.out.println("What grade d'you wanna see ?");
        grade = input.next();
        if (grade.equalsIgnoreCase("10")) {
            grades();
        } else if (grade.equalsIgnoreCase("11")) {
            grades();
        } else if (grade.equalsIgnoreCase("12")) {
            grades();
        } else {
            System.out.println("System Error: Unknown grade");
        }

        input.close();
    }

    // Grades

    public static void grades() {
        ArrayList<String> gradeList = new ArrayList<String>();
        // gradeList.add("Monday");
        // gradeList.add("Tuesday");
        // gradeList.add("Wednesy");
        // gradeList.add("Monday");
        // gradeList.add("Monday");
        // gradeList.add("Monday");
        // gradeList.add("Monday");
        Scanner input = new Scanner(System.in);
        String day;
        System.out.println("What day d'you wanna see?");
        day = input.next();
        if (day.equalsIgnoreCase("Monday")) {
            System.out.println("Is it 1st of the month or is there a school event? [Yes/No]");
            String monday = input.next();
            if (monday.equalsIgnoreCase("Yes")) {
                System.out.println(
                        "1. White Shirt.\n2. White Trousers.\n3. Moklet red suit\n4. Black loafers and white socks\n5. Black Tie and a hat");
            } else if (monday.equalsIgnoreCase("No")) {
                System.out.println(
                        "1. White Shirt.\n2. White Trousers.\n3. Black loafers and white socks\n4. Black Tie and a hat");
            } else {
                System.out.println("System error : Input Invalid");
            }
        } else if (day.equalsIgnoreCase("Tuesday")) {
            System.out.println("1. plain white shirt and blue trousers\n2. blue tie\n3. black shoes and white socks");
        } else if (day.equalsIgnoreCase("Wednesday")) {
            System.out.println("1. one-year shirt and light cream trousers");
        } else if (day.equalsIgnoreCase("Thursday")) {
            System.out.println("is it the last day of the month ?");
            String thursday = input.next();
            if (thursday.equalsIgnoreCase("yes")) {
                System.out.println("1. traditional dress");
            } else if (thursday.equalsIgnoreCase("No")) {
                System.out.println("1. moklet batik clothes\n2. black trousers");
            } else {
                System.out.println("System Error : Syntax Invalid ");
            }
        } else if (day.equalsIgnoreCase("Friday")) {
            System.out.println("1. Scout Uniform");
        } else {
            System.out.println("Invalid");
        }

        input.close();
    }

    // Month selection methods

    public static String january() {
        System.out.println("-");
        return "January";
    }

    public static String february() {
        System.out.println("-");
        return "February";
    }

    public static String march() {
        System.out.println("-");
        return "March";
    }

    public static String april() {
        System.out.println("-");
        return "April";
    }

    public static String may() {
        System.out.println("-");
        return "May";
    }

    public static String june() {
        System.out.println("-");
        return "June";
    }

    public static String july() {
        System.out.println("1. MPLS 33 Generation");
        return "July";
    }

    public static String august() {
        System.out.println("1. Indonesia Indepence Day");
        return "August";
    }

    public static String september() {
        System.out.println("1. Moklet Youth Digitalent");
        return "September";
    }

    public static String october() {
        System.out.println("1. Dies natalis");
        return "Oktober";
    }

    public static String november() {
        System.out.println("1. UKL & P5");
        return "November";
    }

    public static String december() {
        System.out.println("1. Mobi (Moklet Bilingual)");
        return "December";
    }
}
