package Array;
import java.util.Scanner;

public class menuSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[]menu= {"Nasi Goreng", "Mie Goreng", "Roti Bakar",
            "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        System.out.println("daftar menu");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i+1)+". "+menu[i]);
        }
        System.out.println("Masukkan nama makanan/minuman yang ingin dicari: ");
        String cari=sc.nextLine();
        boolean ditemukan=false;
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cari)) {
                System.out.println( menu[i] +" tersedia di menu");
                ditemukan=true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("menu " + cari + " tidak ada di menu");
        }
        sc.close();
    }
}
