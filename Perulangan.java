
import java.util.Scanner;

public class Perulangan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            System.out.print("Masukkan jumlah hari masuk kampus: ");
            int jumlahHari = scanner.nextInt();
            scanner.nextLine();
            double totalTarif = 0;
            for (int i = 1; i <= jumlahHari; i++) {
                System.out.print("Hari ke-" + i + "(motor/mobil): ");
                String jenisKendaraan = scanner.nextLine();
                double tarifPerHari;
                if (jenisKendaraan.equalsIgnoreCase("mobil")) {
                    tarifPerHari = 5000;
                } else if (jenisKendaraan.equalsIgnoreCase("motor")) {
                    tarifPerHari = 2000;
                } else {
                    System.out.println("Jenis kendaraan tidak valid. Gunakan 'mobil' atau 'motor'.");
                    scanner.close();
                    return;
                }
                totalTarif += tarifPerHari;
            }
            System.out.printf("Total tarif: " + totalTarif);
            scanner.close();
    }
}
