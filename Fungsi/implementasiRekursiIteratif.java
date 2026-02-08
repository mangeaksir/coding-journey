package Fungsi;
import java.util.Scanner;

public class implementasiRekursiIteratif {
    static int totalRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return n + totalRekursif(n-1);
        }
    }

    static int totalIteratif(int n, Scanner sc) {
        int total = 0;

        for (int i = n; i >= 1; i--) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            int angka = sc.nextInt();
            total += angka;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int n = sc.nextInt();

        int totalInput = totalIteratif(n, sc);
        System.out.println("Total dari " + n + " angka yang dimasukkan adalah: " + totalInput);
    }
}
