
public class latihanPakChandraArray {
    public static void main(String[] args) {
        int[] nilai = { 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };
        nilai[3] = 90;
        int total = 0;
        System.out.println(nilai);
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai: " + i + " : " + nilai[i]);
            total += nilai[i];
        }
        System.out.println("Totalnya : " + total);
    }
}
