public class Challenge2 {
    static void main() {
        String name = "Budi";
        int score = 85;

        char grade;

        if (score >= 90 && score <= 100) {
            grade = 'A';
        } else if (score >= 80 && score <= 89) {
            grade = 'B';
        } else if (score >= 70 && score <= 70) {
            grade = 'C';
        } else if (score >= 60 && score <= 60) {
            grade = 'D';
        } else {
            grade = 'E';
        }

        String status = (score >= 70) ? "Lulus" : "Tidak Lulus";

        System.out.println("===Hasil Penilaian===\n");
        System.out.println("Nama: "+name);
        System.out.println("Nilai: "+score);
        System.out.println("Grade: "+grade);
        System.out.println("Status: "+status);
    }
}
