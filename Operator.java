public class Operator {
    static void main() {
        byte jumlahkan = 3 + 2;
        byte x = 2;
        byte y = 4;
        int hasil = jumlahkan * (x + y);

        int a = hasil;
        a += 5;
        System.out.println(jumlahkan);
        System.out.println(hasil);
        System.out.println("hasil : "+ a);

        boolean bandingan = hasil < a;
        System.out.println(bandingan);

        String username = "dimass";
        String password = "dim1234";

        Boolean cekUsername = username.equals("dimass");
        Boolean cekPassword = password.equals("dimm1234");

        Boolean loginSuccess = cekUsername && cekPassword;

        System.out.println(loginSuccess);
    }
}
