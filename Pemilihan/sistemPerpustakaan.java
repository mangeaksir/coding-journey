package Pemilihan;
import java.util.Scanner;

public class sistemPerpustakaan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        boolean kartuMahasiswa, registrasiOnline;
        System.out.print("Apakah memiliki kartu mahasiswa? (true/false): ");
        kartuMahasiswa = sc.nextBoolean();
        System.out.print("Apakah sudah registrasi online? (true/false): ");
        registrasiOnline = sc.nextBoolean();

        if (kartuMahasiswa || registrasiOnline) {
            System.out.println("Boleh Masuk");
        } else { 
            System.out.println("Tidak Boleh Masuk");
        }
        sc.close();
    }
}
