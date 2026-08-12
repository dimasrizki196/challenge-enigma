public class Conditional {
    static void main() {
        String username = "dimass";
        String password = "dim1234";

        Boolean cekUsername = username.equals("dimass");
        Boolean cekPassword = password.equals("dim1234");

        Boolean loginSuccess = cekUsername && cekPassword;

        if (cekUsername && cekPassword) {
            System.out.printf("User dengan username %s, Berhasil Login!", username);
        }

        String respond = loginSuccess ? "\nWellcome" : "Password dan Username Salah";
        System.out.println(respond);
    }
}
