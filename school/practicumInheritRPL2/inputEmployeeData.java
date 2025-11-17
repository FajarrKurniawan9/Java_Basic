package practicumInheritRPL2;

// import java.util.Scanner;

public class inputEmployeeData {
    String name, gender, employeeNum, division;
    int gaji;

    public void identity() {
        System.out.println("Berikut identitas pegawai : ");
    }

    public String setName(String name) {
        this.name = name;
        return name;
    }

    public String setGender(String gender) {
        this.gender = gender;
        return gender;
    }

    public void division(String division) {
        this.division = division;
        System.out.println("Bekerja di bagian " + division);
    }

    void Salary(int gaji) {
        this.gaji = gaji;
        System.out.println("Gaji utama yang didapat " + gaji);
    }

    void Salary(int gaji, int times) {
        int totalGaji = times * gaji;
        System.out.println("Gaji yang didapat jika bekerja secara baik menjadi " + totalGaji);
    }
}
