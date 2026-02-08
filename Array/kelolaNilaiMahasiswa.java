package Array;
import java.util.Scanner;

public class kelolaNilaiMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan banyak nilai mahasiswa yang akan diinput: ");
        int n = sc.nextInt();
        int[]nilai = new int[n];
        int total=0;

        for (int i=0; i<n; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i+1)+": ");
            nilai[i] = sc.nextInt();
            total+= nilai [i];
        }
        double rata2 = (double) total/n;
        int tertinggi = nilai [0];
        int terendah = nilai [0];
        for (int i=1; i<n; i++) {
            if (nilai[i]>tertinggi) {
                tertinggi=nilai[i];
            }
            if (nilai[i]<terendah) {
                terendah = nilai[i];
            }
        }
        System.out.print("Semua nilai mahasiswa: ");
        for(int i=0; i<n; i++) {
            System.out.print(nilai[i]+" ");
        }
        System.out.println("\nrata rata: "+rata2);
        System.out.println("nilai tertinggi: "+tertinggi);
        System.out.println("nilai terendah: "+terendah);

        sc.close();
    }
}
