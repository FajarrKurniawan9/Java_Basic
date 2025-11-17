public class switchingArray {
    public static void main(String[] args) {
        // Array awal
        int[] array = { 1, 2, 3, 4, 5 };

        System.out.println("Array sebelum dibalik:");
        printArray(array);

        // Membalik urutan elemen array
        reverseArray(array);

        System.out.println("Array setelah dibalik:");
        printArray(array);
    }

    // Metode untuk membalik array
    public static void reverseArray(int[] array) {
        int left = 0, right = array.length - 1;

        while (left < right) {
            // Tukar elemen kiri dan kanan
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            // Perbarui indeks
            left++;
            right--;
        }
    }

    // Metode untuk mencetak array
    public static void printArray(int[] array) {
        System.out.print("{");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
