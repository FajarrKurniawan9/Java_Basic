/**
 * pakchusnitugas
 */
import java.util.Scanner;

public class pakchusnitugas {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalBudget = 0;
        int totalExpense = 0;
        System.out.print("Masukkan Uang Mingguan Mu : ");
        totalBudget = input.nextInt();
        int day = 1;
        while (day <= 7 && totalBudget > 0) {
            System.out.print("Masukkan pengeluaran hari ke-" + day + ": Rp ");
            int dailyExpense = input.nextInt();
            totalExpense += dailyExpense;
            day++;

            if (dailyExpense > totalBudget) {
                System.out.println("Peringatan: Pengeluaran hari ini melebihi anggaran.");
                day--;
                System.out.print("Masukkan lagi pengeluaran Hari-" + day + " : ");
                dailyExpense = input.nextInt();
                break;
            } else if (dailyExpense == totalBudget) {
                day += 10;
                System.out.println("Uang Mingguan Habis, puasa yaa");
                break;
            } else if (totalExpense > totalBudget) {
                System.out.println("Peringatan: Pengeluaran hari ini melebihi anggaran.");
                day--;
                System.out.print("Masukkan lagi pengeluaran Hari-" + day + " : ");
                dailyExpense = input.nextInt();
            }else if (totalExpense == totalBudget) {
                day += 10;
                System.out.println("Uang Mingguan Habis, puasa yaa");
                break;
            }
        }
        System.out.println("Total Pengeluaran Minggu Ini : " + totalExpense);
        input.close();
    }
}