import java.util.Scanner;

public class InputSimpel {
    static void main() {
        Scanner inputUser = new Scanner(System.in);

        System.out.println("Masukan Nama Lengkap anda!");
        String namaAnda = inputUser.nextLine();
        System.out.println("Hallo " + namaAnda + ". Anda berhasil memasukan nama");

        System.out.println("Masukan Umur anda!");
        int umurAnda =  inputUser.nextInt();
        inputUser.nextLine();
        System.out.println("Umur anda " + umurAnda + " Tahun");

        System.out.println("Masukan Email anda!");
        String emailAnda = inputUser.nextLine();
        System.out.println(emailAnda + " Email anda berhasil tersimpan");
        inputUser.close();
    }
}
