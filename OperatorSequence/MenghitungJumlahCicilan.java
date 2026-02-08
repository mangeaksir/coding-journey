package OperatorSequence;
import java.util.Scanner;

public class MenghitungJumlahCicilan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hargaMotor, uangMuka, lamaCicilan;
        double sisa, totalBunga, totalBayar, cicilanPerBulan, bunga=0.01;

        System.out.println("masukkan harga motor: ");
        hargaMotor = sc.nextInt();
        System.out.println("masukkan uang muka");
        uangMuka = sc.nextInt();
        System.out.println("masukkan lama cicilan");
        lamaCicilan = sc.nextInt();

        sisa = hargaMotor-uangMuka;
        totalBunga = bunga*sisa*lamaCicilan;
        totalBayar = sisa+totalBunga;
        cicilanPerBulan = totalBayar/lamaCicilan;

        System.out.println("jumlah cicilan per bulan yang harus dibayar: " + cicilanPerBulan);

        sc.close();
    }
}
