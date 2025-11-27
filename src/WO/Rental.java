package WO;

import java.util.Scanner;

public class Rental {

    public static void pilihan() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== WEDDING ONLINE SERVICE ===");
        System.out.println("1. Paket Silver   - Rp5.000.000/hari");
        System.out.println("2. Paket Gold     - Rp7.500.000/hari");
        System.out.println("3. Paket Platinum - Rp10.000.000/hari");
        System.out.println("4. Paket Diamond  - Rp15.000.000/hari");
        System.out.print("Pilih paket (1-4): ");
        
        int pilih = input.nextInt();
        int harga = 0;
        String namaPaket = "";

        switch (pilih) {
            case 1 -> {
                namaPaket = "Paket Silver";
                harga = 5000000;
            }
            case 2 -> {
                namaPaket = "Paket Gold";
                harga = 7500000;
            }
            case 3 -> {
                namaPaket = "Paket Platinum";
                harga = 10000000;
            }
            case 4 -> {
                namaPaket = "Paket Diamond";
                harga = 15000000;
            }
            default -> {
                System.out.println("Pilihan tidak valid!");
                return;
            }
        }

        System.out.print("Berapa hari disewa: ");
        int hari = input.nextInt();
        int total = harga * hari;

        System.out.println("\n=== RINCIAN PEMESANAN ===");
        System.out.println("Paket: " + namaPaket);
        System.out.println("Durasi: " + hari + " hari");
        System.out.println("Total Bayar: Rp" + total);
        System.out.println("===========================");
    }
}
