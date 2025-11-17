import java.util.ArrayList;

public class Latihan_Produktif_PG7 {
    public static void main(String[] args) {
        // ArrayList<Integer> nilai = new ArrayList<Integer>();
        // nilai.add(100);
        // nilai.add(90);
        // nilai.add(80);
        // nilai.add(70);

        // System.out.println("Nilai ke 3 : " + nilai.get(3));
        // for (int i = 0; i < nilai.size(); i++) {
        // System.out.println("Nilai ke : " + i + " Adalah : "+ nilai.get(i));
        // }
        // System.out.println(nilai);
        // int[][] arr = {
        // { 0, 10 },
        // { 1, 20 },
        // { 2, 30 },
        // };

        // System.out.println("Array 2D [0,0]" + arr[0][0]);
        // System.out.println("Array 2D [0,0]" + arr[0][1]);
        // System.out.println("Array 2D [0,0]" + arr[1][0]);
        // System.out.println("Array 2D [0,0]" + arr[1][1]);

        // for (int i = 0; i < arr.length; i++) {
        // for (int j = 0; j < arr[i].length; j++) {
        // System.out.print(arr[i][j] + " ");
        // }
        // System.out.println();
        // }
        ArrayList<String> nama = new ArrayList<String>();
        nama.add("Tristan");
        nama.add("Fajar");
        nama.add("Fahri");
        nama.add("Faith");
        nama.add("Haickal");
        nama.add("Sandi");
        System.out.println(nama);
        nama.set(1, "Bilal");
        nama.remove(3);
        System.out.println(nama);
        System.out.println("Ukuran Array : " + nama.size());
        System.out.println("Haickal Berada diindex " + nama.indexOf("Haickal"));
        System.out.println("Apakah ada Faith didalam array nama ? : " + nama.contains("Faith"));
        System.out.println("Apakah Array nama kosong ? : " + nama.isEmpty());
        nama.clear();
        System.out.println(nama);
        System.out.println("Apakah Array nama kosong ? : " + nama.isEmpty());
        for (int i = 0; i < 5; i++) {
            nama.add("Anggota " + (i + 1));
            System.out.println(nama.get(i));
        }
        System.out.println(nama);
    }
}
