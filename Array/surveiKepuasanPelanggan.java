package Array;
import java.util.Scanner;

public class surveiKepuasanPelanggan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] survey = new int [10][6];
        
        System.out.println("---Input Hasil Survey Kepuasan Pelanggan---");
        for (int i = 0; i < survey.length; i++) {
            System.out.println("Responden ke-"+(i+1));
            for (int j = 0; j < survey[i].length; j++) {
                int nilai;
                do {
                    System.out.print("Nilai pertanyaan ke-"+(j+1)+(" (1-5): "));
                    nilai = sc.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("Tidak Valid");
                    }
                } while (nilai < 1 || nilai > 5);
                survey[i][j] = nilai;
            }
        }
        
        System.out.println("\n---Rata-Rata per responden---");
        for (int i = 0; i < survey.length; i++) {
            int total = 0;
            for (int j = 0; j < survey[i].length; j++) {
                total +=survey[i][j];
            }
            double rataResponden = total/6.0;
            System.out.println("Rata-rata responden ke-" + (i + 1) + " = " + rataResponden);
        }
        
        System.out.println("---Rata-Rata per pertanyaan---");
        for (int j = 0; j < 6; j++) {
            int total = 0;
            for (int i = 0; i < 10; i++) {
                total+=survey[i][j];
            }
            double rataPertanyaan = total/10.0;
            System.out.println("Rata-Rata pertanyaan ke-"+(j+1)+" = "+ rataPertanyaan);
        }

        System.out.println("---Rata Keseluruhan---");
        int totalKeseluruhan = 0;
        int jumlahData = 10*6;

        for (int i = 0; i < survey.length; i++) {
            for (int j = 0; j < survey[i].length; j++) {
                totalKeseluruhan += survey[i][j];
            }
        }
        double rataKeseluruhan = totalKeseluruhan / (double) jumlahData;
        System.out.println("Rata-rata = " + rataKeseluruhan);

        sc.close();
    }
}

