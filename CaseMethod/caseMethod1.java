package CaseMethod;

import java.util.Scanner;

public class caseMethod1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== INPUT DATA MAHASISWA =====");
        System.out.print("Nama : ");
        String namaMahasiswa = sc.nextLine();
        System.out.print("NIM : ");
        int nim = sc.nextInt();

        System.out.println("\n--- Mata Kuliah 1: Algoritma dan Pemrograman ---");
        System.out.print("Nilai UTS : ");
        int nilaiUTSAlg = sc.nextInt();
        System.out.print("Nilai UAS : ");
        int nilaiUASAlg = sc.nextInt();
        System.out.print("Nilai Tugas : ");
        int nilaiTugasAlg = sc.nextInt();

        System.out.println("\n--- Mata Kuliah 2: Struktur Data ---");
        System.out.print("Nilai UTS : ");
        int nilaiUTSStruktur = sc.nextInt();
        System.out.print("Nilai UAS : ");
        int nilaiUASStruktur = sc.nextInt();
        System.out.print("Nilai Tugas : ");
        int nilaiTugasStruktur = sc.nextInt();

        double nilaiAkhirAlg = (0.3 * nilaiUTSAlg) + (0.4 * nilaiUASAlg) + (0.3 * nilaiTugasAlg);
        double nilaiAkhirStruktur = (0.3 * nilaiUTSStruktur) + (0.4 * nilaiUASStruktur) + (0.3 * nilaiTugasStruktur);
        String nilaiHurufAlg, statusAlg, nilaiHurufString, statusStruktur;

        if (nilaiAkhirAlg >= 80 && nilaiAkhirAlg <= 100) {
            nilaiHurufAlg = "A";
        } else if (nilaiAkhirAlg > 73 && nilaiAkhirAlg <= 80) {
            nilaiHurufAlg = "B+";
        } else if (nilaiAkhirAlg > 65 && nilaiAkhirAlg <= 73) {
            nilaiHurufAlg = "B";
        } else if (nilaiAkhirAlg > 60 && nilaiAkhirAlg <= 65) {
            nilaiHurufAlg = "C+";
        } else if (nilaiAkhirAlg > 50 && nilaiAkhirAlg <= 60) {
            nilaiHurufAlg = "C";
        } else if (nilaiAkhirAlg > 39 && nilaiAkhirAlg <= 50) {
            nilaiHurufAlg = "D";
        } else {
            nilaiHurufAlg = "E";
        }
    
        if (nilaiAkhirAlg >= 60) {
            statusAlg = "LULUS";
        } else {
            statusAlg = "TIDAK LULUS";
        }

        if (nilaiAkhirStruktur >= 80 && nilaiAkhirStruktur <= 100) {
            nilaiHurufString = "A";
        } else if (nilaiAkhirStruktur > 73 && nilaiAkhirStruktur <= 80) {
            nilaiHurufString = "B+";
        } else if (nilaiAkhirStruktur > 65 && nilaiAkhirStruktur <= 73) {
            nilaiHurufString = "B";
        } else if (nilaiAkhirStruktur > 60 && nilaiAkhirStruktur <= 65) {
            nilaiHurufString = "C+";
        } else if (nilaiAkhirStruktur > 50 && nilaiAkhirStruktur <= 60) {
            nilaiHurufString = "C";
        } else if (nilaiAkhirStruktur > 39 && nilaiAkhirStruktur <= 50) {
            nilaiHurufString = "D";
        } else {
            nilaiHurufString = "E";
        }

        if (nilaiAkhirStruktur >= 60) {
            statusStruktur = "LULUS";
        } else {
            statusStruktur = "TIDAK LULUS";
        }

        double rataRataNilaiAkhir = (nilaiAkhirAlg + nilaiAkhirStruktur) / 2;
        String statusKelulusan;

        if (statusAlg.equals("LULUS") && statusStruktur.equals("LULUS")) {
            if (rataRataNilaiAkhir >= 70 ) 
                statusKelulusan = "LULUS";
            else
                statusKelulusan = "TIDAK LULUS (Rata-rata < 70)";
        } else {
            statusKelulusan = "TIDAK LULUS(salah satu atau kedua mata kuliah < 70)";
        }

        System.out.println("\n================== HASIL PENILAIAN AKADEMIK ==================");
        System.out.println("Nama : " + namaMahasiswa);
        System.out.println("NIM : " + nim);

        System.out.println("\nMata Kuliah \t\tUTS\tUAS\tTugas\tNilai Akhir\tNilai Huruf\tStatus");
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Algoritma Pemrograman \t" + nilaiUTSAlg + "\t" + nilaiUASAlg + "\t" + nilaiTugasAlg + "\t" + String.format("%.2f", nilaiAkhirAlg) + "\t\t" + nilaiHurufAlg + "\t\t" + statusAlg);
        System.out.println("Struktur Data \t\t" + nilaiUTSStruktur + "\t" + nilaiUASStruktur + "\t" + nilaiTugasStruktur + "\t" + String.format("%.2f", nilaiAkhirStruktur) + "\t\t" + nilaiHurufString + "\t\t" + statusStruktur);
        System.out.println("\nRata-rata Nilai Akhir :" + String.format("%.2f", rataRataNilaiAkhir));
        System.out.println("Status Kelulusan : " + statusKelulusan);

        sc.close();
    }
}
