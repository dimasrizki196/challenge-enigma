public class SwitchCase {
    static void main() {
        System.out.println("Berapa hasil 8 + 2?");
        System.out.println(" a. 12 \n b. 10 \n c. 15 \n d. 11");

        System.out.println("\n jawaban benar:");
        char jawaban = 'b';

        switch (jawaban){
            case 'a':
                System.out.println("a. 12");
                break;
            case 'b':
                System.out.println("a. 10");
                break;
            case 'c':
                System.out.println("a. 15");
                break;
            case 'd':
                System.out.println("a. 11");
                break;
        }

        int hari =  0;
        String namaHari = "";
        String statusHari = "";

        switch (hari) {
            case 1:
                namaHari = "Senin";
                statusHari = "Hari Kerja";
                break;
            case 2:
                namaHari = "Selasa";
                statusHari = "Hari Kerja";
                break;
            case 3:
                namaHari = "Rabu";
                statusHari = "Hari Kerja";
                break;
            case 4:
                namaHari = "Kamis";
                statusHari = "Hari Kerja";
                break;
            case 5:
                namaHari = "Jumat";
                statusHari = "Hari Kerja";
                break;
            case 6:
                namaHari = "Sabtu";
                statusHari = "Hari Libur";
                break;
            case 7:
                namaHari = "Minggu";
                statusHari = "Hari Libur";
                break;
            default:
                namaHari = "Tidak Valid";
                statusHari = "Hari Tidak Valid";
                break;
        }

        if (hari >= 1 && hari <= 7) {
            System.out.println("Hari ke-" + hari + " adalah " + namaHari + " -> " + statusHari);
        } else {
            System.out.println("Nomor hari " + hari + " adalah " + statusHari);
        }

        int hari1 = 8;

        switch (hari1) {
            case 1:
                System.out.println("Senin");
                break;
            case 2:
                System.out.println("Selasa");
                break;
            case 3:
                System.out.println("Rabu");
                break;
            case 4:
                System.out.println("Kamis");
                break;
            case 5:
                System.out.println("Jumat");
                break;
            case 6:
                System.out.println("Sabtu");
                break;
            case 7:
                System.out.println("Minggu");
                break;
            default:
                System.out.println("Hari tidak valid!");
        }

        // jenis 2
        int day = 1;
        switch (hari) {
            case 1 -> System.out.println("Ini hari Senin");
            case 2 -> System.out.println("Ini hari Selasa");
            case 3 -> System.out.println("Ini hari Rabu");
            case 4 -> System.out.println("Ini hari Kamis");
            case 5 -> System.out.println("Ini hari Jumat");
            case 6 -> System.out.println("Ini hari Sabtu");
            case 7 -> System.out.println("Ini hari Minggu");
            default -> System.out.println("Hari tidak valid ih!!");
        }

        // jenis 3
        int days = 1;
        String namaHari1 = String.valueOf(switch (days) {
            case 1 -> "Ini hari Senin";
            case 2 -> "Ini hari Selasa";
            case 3 -> "Ini hari Rabu";
            case 4 -> "Ini hari Kamis";
            case 5 -> "Ini hari Jumat";
            case 6 -> "Ini hari Sabtu";
            case 7 -> "Ini hari Minggu";
            default -> "Hari tidak valid ih!!";
        });

        // jenis 4
        int day2 = 1;
        switch (day2) {
            case 1,2,3,4,5 -> System.out.println("Ini hari kerja");
            case 6,7 -> System.out.println("Ini hari libur");
            default -> System.out.println("Hari tidak valid ih!!");
        }
    }
}
