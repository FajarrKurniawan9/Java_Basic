package personal.nyoba;

// import java.util.Arrays;

public class soal3no3 {
    public static void main(String[] args) {
        int[] nilai = { 1, 2, 2, 3, 3, 3, 4, 4, 4, 5 };
        int total = 1;
        for (int i = 0; i <= nilai.length - 2; i++) {
            if (nilai[i] != nilai[i + 1]) {
                total++;
            }
        }
        System.out.println(total);

        int[] frequent = new int[total];
        for (int i = 0; i < nilai.length; i++) {
            for (int j = 0; j < frequent.length; j++) {
                if (nilai[i] == j + 1) {
                    frequent[j]++;
                }
            }
        }
        for (int i = 0; i < frequent.length; i++) {
            System.out.println(i + 1 + " muncul " + frequent[i] + " kali ");
        }
    }
}
