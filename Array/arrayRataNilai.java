package Array;
import java.util.Scanner;

public class arrayRataNilai {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMhs = sc.nextInt();
        int[]nilaiMhs=new int[jumlahMhs];
        double totalLulus=0, totalTidakLulus=0, rataLulus=0, rataTidakLulus=0;
        int jumlahLulus=0, jumlahTidakLulus=0;
        
        for (int i=0; i<jumlahMhs; i++){
            System.out.print("Masukkan nilai mahasiswa ke-"+(i+1)+" : ");
            nilaiMhs[i]=sc.nextInt();
            if (nilaiMhs[i]>70) {
                totalLulus += nilaiMhs[i];
                jumlahLulus++;
            } else {
                totalTidakLulus += nilaiMhs[i];
                jumlahTidakLulus++;
            }
        }

        if (jumlahLulus>0) {
            rataLulus = totalLulus/jumlahLulus;
        }
        if (jumlahTidakLulus>0){
            rataTidakLulus = totalTidakLulus / jumlahTidakLulus;
        }
        System.out.println("Rata-rata nilai lulus = "+rataLulus);
        System.out.println("Rata-rata nilai tidak lulus = "+rataTidakLulus);

        sc.close();
    }
}
