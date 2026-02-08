package VariabelTipeDataOperatorInputOuput;
import java.util.Scanner;

public class StudiKasus2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int panjang_tanah, lebar_tanah, diameter_lingkaran, sisi_persegi, luas_tanah, luas_kolam_persegi;
        double jari_jari, luas_kolam_lingkaran, total_luas_kolam, luas_rumput;

        System.out.println ("masukkan lebar: ");
        lebar_tanah = sc.nextInt();
        System.out.println ("masukkan panjang: ");
        panjang_tanah = sc.nextInt();
        System.out.println("masukkan diameter: ");
        diameter_lingkaran = sc.nextInt();
        System.out.println("masukkan sisi ");
        sisi_persegi = sc.nextInt();

        luas_tanah = panjang_tanah*lebar_tanah;
        jari_jari = diameter_lingkaran/2;
        luas_kolam_lingkaran = 2*(3.14*jari_jari*jari_jari);
        luas_kolam_persegi = sisi_persegi*sisi_persegi;
        total_luas_kolam = luas_kolam_lingkaran+luas_kolam_persegi;
        luas_rumput = luas_tanah-total_luas_kolam; 

        System.out.println ("total luas tanah yang akan ditanami rumput adalah " + luas_rumput);

        sc.close();
    }
}
