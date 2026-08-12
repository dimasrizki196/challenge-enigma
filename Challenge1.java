import java.util.Scanner;

public class Challenge1 {
    static void main() {
        Scanner input = new Scanner(System.in);
        String pilihan;

        do {
            System.out.println("=== Kasir Mini ===");
            System.out.print("Nama Customer: ");
            String namaCustomer = input.nextLine();
            System.out.print("Nama Produk: ");
            String namaProduk = input.nextLine();
            int hargaProduk;
            do {
                System.out.print("Harga Produk: ");
                hargaProduk = input.nextInt();

                if (hargaProduk < 0) {
                    System.out.println("Peringatan: Harga tidak boleh kurang dari 0! Silakan masukkan ulang.");
                }
            } while (hargaProduk < 0);
            System.out.print("Jumlah Produk: ");
            int jumlahProduk;
            do {
                System.out.print("Jumlah Produk: ");
                jumlahProduk = input.nextInt();

                if (jumlahProduk < 0) {
                    System.out.println("Peringatan: jumlah tidak boleh kurang dari 0! Silakan masukkan ulang.");
                }
            } while (jumlahProduk < 0);

            input.nextLine();

            int subTotal = hargaProduk * jumlahProduk;
            double presentaseDiskon = 0;
            String teksDiskon = "0%";

            if (subTotal >= 200000){
                presentaseDiskon = 0.15;
                teksDiskon = "15%";
            } else if (subTotal >= 100000) {
                presentaseDiskon = 0.10;
                teksDiskon = "10%";
            } else if (subTotal >= 50000) {
                presentaseDiskon = 0.05;
                teksDiskon = "5%";
            } else {
                presentaseDiskon = 0.00;
                teksDiskon = "0%";
            }

            int potongan = (int) (subTotal * presentaseDiskon);
            int total = subTotal - potongan;

            System.out.println();
            System.out.println("=== STRUK PEMBELIAN ===");
            System.out.println("Customer : " + namaCustomer);
            System.out.println("Barang   : " + namaProduk);
            System.out.println("Harga    : Rp " + hargaProduk);
            System.out.println("Jumlah   : " + jumlahProduk);
            System.out.println("SubTotal : Rp " + subTotal);
            System.out.println("Diskon   : " + teksDiskon);
            System.out.println("Potongan : Rp " + potongan);
            System.out.println("Total    : Rp " + total);
            System.out.println("Terima kasih sudah berbelanja!");
            System.out.println();

            System.out.print("Input transaksi baru? (y/t): ");
            pilihan = input.nextLine();
            System.out.println();

        } while (pilihan.equalsIgnoreCase("y"));

        System.out.println("Program kasir ditutup. Sampai jumpa!");
        input.close();
    }
}
