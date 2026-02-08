package OperatorSequence;
import java.util.Scanner;

public class MenghitungBiayaBensin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jarak;
        double konsumsi=2, hargaBensin=10000, liter, biayaBensin;
        

        System.out.println("masukkan jarak: ");
        jarak = sc.nextInt();
        
        liter = jarak/konsumsi;
        biayaBensin = liter*hargaBensin;

        System.out.println("biaya bensin yang diperlukan adalah: " + biayaBensin);
        sc.close();

    }
}
