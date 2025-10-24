import java.util.Scanner;

public class casemethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input Data Mahasiswa
        System.out.println("===== INPUT DATA MAHASISWA =====");
        System.out.print("Nama : ");
        String nama = sc.nextLine();
        System.out.print("NIM : ");
        double nim = sc.nextDouble();

        // Input Mata Kuliah 1: Algoritma dan Pemrograman
        System.out.println("\n---- Mata Kuliah 1: Algoritma dan Pemrograman ----");
        System.out.print("Nilai UTS : ");
        double utsAlgoritma = sc.nextDouble();
        System.out.print("Nilai UAS : ");
        double uasAlgoritma = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double tugasAlgoritma = sc.nextDouble();

        // Hitung Nilai Akhir Mata Kuliah 1
        double nilaiAkhirAlgoritma = (utsAlgoritma * 0.3) + (uasAlgoritma * 0.4) + (tugasAlgoritma * 0.3);
        String statusAlgoritma;
        if (nilaiAkhirAlgoritma >= 60) {
            statusAlgoritma = "LULUS";
        } else {
            statusAlgoritma = "TIDAK LULUS";
        }

        // Input Mata Kuliah 2: Struktur Data
        System.out.println("\n---- Mata Kuliah 2: Struktur Data ----");
        System.out.print("Nilai UTS : ");
        double utsData = sc.nextDouble();
        System.out.print("Nilai UAS : ");
        double uasData = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double tugasData = sc.nextDouble();

        // Hitung Nilai Akhir Mata Kuliah 2
        double nilaiAkhirStruktur = (utsData * 0.3) + (uasData * 0.4) + (tugasData * 0.3);
        String statusStruktur;
        if (nilaiAkhirStruktur >= 60) {
            statusStruktur = "LULUS";
        } else {
            statusStruktur = "TIDAK LULUS";
        }

        // Hitung Rata-rata
        double rataRata = (nilaiAkhirAlgoritma + nilaiAkhirStruktur) / 2;

        
        // Output
        System.out.println("\n============= HASIL PENILAIAN AKADEMIK =============");
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);

        System.out.println("\n========== Algoritma Pemrograman ==========");
        System.out.println("Nilai UTS : " + utsAlgoritma);
        System.out.println("Nilai UAS : " + uasAlgoritma);
        System.out.println("Nilai Tugas : " + tugasAlgoritma);
        System.out.println("Nilai Akhir : " + nilaiAkhirAlgoritma);
        System.out.println("Status : " + statusAlgoritma);

        System.out.println("\n========== Struktur Data ==========");
        System.out.println("Nilai UTS : " + utsData);
        System.out.println("Nilai UAS : " + uasData);
        System.out.println("Nilai Tugas : " + tugasData);
        System.out.println("Nilai Akhir : " + nilaiAkhirStruktur);
        System.out.println("Status : " + statusStruktur);

        System.out.println("\nRata Rata Nilai : " + rataRata);
        sc.close();
    }
}
