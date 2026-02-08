package Array;
import java.util.Scanner;

public class pemesananMakananDanMinuman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah pesanan: ");
        int jumlah=sc.nextInt();
        sc.nextLine();

        String[]namaPesanan = new String[jumlah];
        double[]hargaPesanan = new double[jumlah];
        double total=0;

        for(int i=0; i<jumlah; i++) {
            System.out.println("Pesanan ke-"+(i+1));
            System.out.print("Nama makanan/minuman: ");
            namaPesanan[i]=sc.nextLine();
            System.out.print("Harga: ");
            hargaPesanan[i]=sc.nextDouble();
            sc.nextLine();
            total += hargaPesanan[i];
        }
        System.out.println("ok");
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i+1)+". "+ namaPesanan[i]+ " - Rp " + hargaPesanan[i]);
        }
        System.out.println("total biaya: Rp "+total);

        sc.close();
    }
}
