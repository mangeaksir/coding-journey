package OperatorSequence;
import java.util.Scanner;

public class MenghitungTotalBayar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double harga;
        double potongan;
        double jml_bayar;
        double diskon=0.15;

        
        System.out.println("masukkan harga");
        harga=sc.nextInt();
        potongan=diskon*harga;
        jml_bayar=harga-potongan;
        System.out.println("Jumlah yang harus anda bayar Rp. " + jml_bayar);
        
        sc.close();
    }
}
