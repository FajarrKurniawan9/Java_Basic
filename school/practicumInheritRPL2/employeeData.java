package practicumInheritRPL2;

// import java.util.*;

public class employeeData extends inputEmployeeData {

    

    // public String setDivision(String division) {
    // this.division = division;
    // return division;
    // }

    public void print() {
        // System.out.println(super.identity);
        System.out.println("Nama = " + this.name);
        System.out.println("Jenis kelamin : " + this.gender);
        System.out.println("No Pegawai : " + Math.random());
        // System.out.println("Bekerja di bagian " + super.division);
    }
}
