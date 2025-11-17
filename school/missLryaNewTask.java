import java.util.*;

public class missLryaNewTask {
    public static void main(String[] args) {
        ArrayList<String> uniformListMonday = new ArrayList<String>();
        ArrayList<String> uniformListTuesday = new ArrayList<String>();
        ArrayList<String> uniformListWednesday = new ArrayList<String>();
        ArrayList<String> uniformListThursday = new ArrayList<String>();
        ArrayList<String> uniformListFriday = new ArrayList<String>();
        Scanner input = new Scanner(System.in);
        int inpt1;
        System.out.println("What do u wanna see ?\n1. Moklet Uniform\n2. Students List\n");
        System.out.print("Input :");
        inpt1 = input.nextInt();

        if (inpt1 == 1) {
            uniformListMonday.add("All-White Uniform n Red Suit n a Cap");
            uniformListMonday.add("All-White Uniform n a Cap");
            uniformListTuesday.add("Blue n White Uniform n Moklet Vest n a Cap(Optional)");
            uniformListWednesday.add("One-Generation Shirt n Moklet Cream Trousers");
            uniformListThursday.add("Traditional Indonesian Clothes/Dress");
            uniformListThursday.add("Moklet Batik Shirt n Moklet Black Trousers");
            uniformListFriday.add("Scout Uniform");
            String dayUniform;
            System.out.println("What day do u wanna see? ");
            dayUniform = input.next();
            if (dayUniform.equalsIgnoreCase("Monday")) {
                System.out.println("Is it the 1st day of the month?");
                String mondaySuit = input.next();
                if (mondaySuit.equals("yes")) {
                    System.out.println(uniformListMonday.get(0));
                } else {
                    System.out.println(uniformListMonday.get(1));
                }
            } else if (dayUniform.equalsIgnoreCase("Tuesday")) {
                System.out.println(uniformListTuesday.get(0));
            } else if (dayUniform.equalsIgnoreCase("Wednesday")) {
                System.out.println(uniformListWednesday.get(0));
            } else if (dayUniform.equalsIgnoreCase("Thursday")) {
                System.out.println("Is it the end of the month ?");
                String thursdayUniform = input.next();
                if (thursdayUniform.equalsIgnoreCase("yes")) {
                    System.out.println(uniformListThursday.get(0));
                } else {
                    System.out.println(uniformListThursday.get(1));
                }
            } else if (dayUniform.equalsIgnoreCase("Friday")) {
                System.out.println(uniformListFriday.get(0));
            } else if (dayUniform.equalsIgnoreCase("Saturday") || dayUniform.equals("Sunday")) {
                System.out.println("Amimir Brotha/Sistha, you're not goin to school on the weekend. Right ?");
            } else {
                System.out.println("Invalid Input");
            }
        } else if (inpt1 == 2) {
            System.out.println("Which year do you wanna see?");
            int year = input.nextInt();
            switch (year) {
                case 2025:
                
                    break;

                case 2024:

                    break;
                case 2023:

                    break;
                default:
                    break;
            }
        } else {
            System.out.println("Invalid Input");
        }
        input.close();
    }
}

// System.out.print(
// "Berapa nilai tertinggi siswa yang lulus di tahun itu? ");
// int graduated = input.nextInt();
// System.out.print(
// "Berapa nilai tertinggi siswa yang tidak lulus di tahun itu ? ");
// int notGraduated = input.nextInt();
// float totalGraduted = graduated % notGraduated;
// System.out.println("Minimum Scores to graduate is : " + totalGraduted);

// System.out.println("Which year do you wanna recap ?");
// int years = input.nextInt();
// switch (years) {
// case 2020:
// System.out.print("Until which years ? ");
// int untilYear = input.nextInt();
// if (untilYear == 2023) {
// System.out.print("How much students that registered in 2020 ? ");
// int students = input.nextInt();
// System.out
// .print("What's the highest total scores that students 1st grade achieve ? ");
// double highestTotalScores1 = input.nextDouble();
// System.out.print("How about the highest total scores 2st grade students
// achieved ? ");
// double highestTotalScores2 = input.nextDouble();
// System.out.print("How about the highest total scores 3st grade students
// achieved? ");
// double highestTotalScores3 = input.nextDouble();
// double totalAllHighestScoresStudents = highestTotalScores1 +
// highestTotalScores2
// + highestTotalScores3;
// double graduateProbability = totalAllHighestScoresStudents / students;
// System.out.println(
// "The probabilities of the students that will graduated is " +
// graduateProbability);
// }

// break;
// case 2021:

// break;
// case 2022:

// break;
// case 2023:

// break;
// case 2024:

// break;
// default:
// System.out.println("Year is not available");
// break;
// }