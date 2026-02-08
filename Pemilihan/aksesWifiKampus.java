package Pemilihan;
import java.util.Scanner;

public class aksesWifiKampus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String  jenisPengguna;
        int sks;

        System.out.print("Masukkan jenis pengguna (dosen/mahasiswa): ");
        jenisPengguna = sc.nextLine();

        if (jenisPengguna.equalsIgnoreCase("dosen")) {
            System.out.println("Akses WiFi kampus diberikan (dosen)");
        } else if (jenisPengguna.equalsIgnoreCase("mahasiswa")) {
            System.out.print("Masukkan jumlah SKS: ");
            sks = sc.nextInt();
            if (sks >= 12) {
                System.out.println("Akses WiFi diberikan (mahasiswa aktif)");
            } else {
                System.out.println("Akses ditolak, SKS kurang dari 12");
            }
        } else {
            System.out.println("Akses ditolak");
        }
        sc.close();
    }
}
