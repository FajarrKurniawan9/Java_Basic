import java.util.Scanner;

public class Latihan_Produktif2 {
    public static void main (String[] args) { 
        double volumePrisma, alasSegitiga, tinggiPrisma, tinggiSegitiga, luasAlas ;
        Scanner input = new Scanner (System.in);
        
        System.out.println("Masukkan Nilai Alas");
        alasSegitiga = input.nextDouble();
        
        System.out.println("Masukkan Nilai Tinggi Segitiga");
        tinggiSegitiga = input.nextDouble();    
        
        luasAlas = alasSegitiga * tinggiSegitiga /2;
        
        System.out.print("Masukkan Nilai Tinggi Prisma");
        tinggiPrisma = input.nextDouble();
        
        volumePrisma = tinggiPrisma * luasAlas;
        System.out.println("Volume Prismanya adalah " + volumePrisma);
        input.close();
    }
}
