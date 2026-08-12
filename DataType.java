public class DataType {
    static void main() {
        byte angka = 3;
        byte angka2 = angka;
        angka = 1;

        System.out.println("angka adalah " + angka);
        System.out.println("angka2 adalah " + angka2);
        System.out.println("kenapa bisa gitu karena variable angka sudah menyimpan angka 3,\nlalu angka2 menyimpan variable angka yang sudah menyimpan angka yaitu 3. lalu pada baris ke 5 variable angka di ubah menjadi angka 1.");

        String namaDepan = "Dimas";
        String namaTengah = "Rizki";
        String namaLengkap = namaDepan + " " + namaTengah;
        namaTengah = "Afifah";

        System.out.println("Nama Saya "+ namaLengkap);
        System.out.println("Panggil saya "+ namaTengah);
    }
}
