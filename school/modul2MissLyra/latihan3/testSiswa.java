package modul2MissLyra.latihan3;

public class testSiswa {

    public static void main(String[] args) {
        // TODO code application logic here
        encapSiswa siswa = new encapSiswa();
        siswa.setName("agus");
        siswa.setAge(20);
        siswa.setAddress("Malang");

        System.out.println("nama: " + siswa.getName()
                + " alamat " + siswa.getAddress() + " berumur " + siswa.getAge()
                + " tahun");
    }

}
