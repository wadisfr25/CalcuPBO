import java.util.Scanner;
public class Percabangan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nilai (0-100): ");
        double nilai = scanner.nextDouble();
        if(nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid. Masukkan nilai antara 0 hingga 100.");
            return;
        }
        if (nilai >= 85) {
            System.out.println("Nilai A");
        } else if (nilai >=70) {
            System.out.println("Nilai B");
        } else if (nilai >= 60) {
            System.out.println("Nilai C");
        } else if (nilai >= 50) {
            System.out.println("Nilai D");
        } else {
            System.out.println("Nilai E");
        }
        if(nilai >= 60) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }
    }
}