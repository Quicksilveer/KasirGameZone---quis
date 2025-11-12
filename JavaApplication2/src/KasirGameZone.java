import java.util.Scanner;

public class KasirGameZone {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaBarang = "";
        long harga = 0, jumlah, total, bayar; 
        double diskon = 0, totalBayar;
        
        System.out.println("=== Program Kasir Sederhana ===");
        System.out.println("Pilih barang yang ingin dibeli:");
        System.out.println("1. Controller PS5                   - Rp 1.599.999");
        System.out.println("2. PS5 Pro                          - Rp 6.999.999");
        System.out.println("3. SteelSeries Apex Pro Keyboard    - Rp 3.999.999");
        System.out.println("4. Kabel Type C to Type C           - Rp 119.999");
        System.out.println("5. Figure Miku                      - Rp 499.999");

        System.out.print("Masukkan nomor barang (1-5): ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1 -> {
                namaBarang = "Controller PS5";
                harga = 1599999L;
            }
            case 2 -> {
                namaBarang = "PS5 Pro";
                harga = 6999999L;
            }
            case 3 -> {
                namaBarang = "Steelseries Apex Pro Keyboard ";
                harga = 3999999L;
            }
            case 4 -> {
                namaBarang = "kabel Type C to Type C";
                harga = 199999L;
            }
            case 5 -> {
                namaBarang = "Figure Miku";
                harga = 499999L;
            }
            default -> {
                System.out.println("Pilihan tidak valid.");
                return;
            }
        }

        System.out.print("Masukkan jumlah barang: ");
        jumlah = input.nextInt(); 
        total = harga * jumlah;

        if (total >= 200000) {
            diskon = 0.20;
        } else if (total >= 100000) {
            diskon = 0.10;
        }
        
        totalBayar = total - (total * diskon);

        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Nama Barang : " + namaBarang);
        System.out.println("Harga Barang: Rp " + harga);
        System.out.println("Jumlah Item     : " + jumlah);
        System.out.println("Total       : Rp " + total);
        System.out.println("Diskon      : " + (diskon * 100) + "%");
        System.out.println("Total Bayar : Rp " + String.format("%.0f", totalBayar));

        System.out.println("===============================");
        System.out.print("Masukkan uang pembayaran: ");
        bayar = input.nextLong(); 
        
        double kembalian = bayar - totalBayar;

        System.out.println("Kembaliane   : Rp " + String.format("%.0f", kembalian));
        System.out.println("=== Terima Kasih Telah belanja di GameZone! Dapatkan poin royalti anda di kasir dan semoga hari anda menyenangkan :D ===");
    }
}