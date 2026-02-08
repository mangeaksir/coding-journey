package VariabelTipeDataOperatorInputOuput;
import java.util.Scanner;

public class StudiKasus1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int gaji_pokok, jumlah_anak, tunjangan_per_anak, total_tunjangan;
        double potongan_pensiun, gaji_bersih;

        System.out.println ("masukkan gaji pokok anda: ");
        gaji_pokok = sc.nextInt();
        System.out.println ("masukkan jumlah anak: ");
        jumlah_anak = sc.nextInt();
        System.out.println("masukkan tunjangan per anak: ");
        tunjangan_per_anak = sc.nextInt();

        total_tunjangan = jumlah_anak*tunjangan_per_anak;
        potongan_pensiun = 0.05*gaji_pokok;
        gaji_bersih = gaji_pokok+total_tunjangan-potongan_pensiun;

        System.out.println ("total tunjangan anak adalah Rp. " + total_tunjangan);
        System.out.println ("potongan pensiun adalah Rp " + potongan_pensiun);
        System.out.println("Gaji bersih anda adalah Rp " + gaji_bersih);

        sc.close();
    }
}
