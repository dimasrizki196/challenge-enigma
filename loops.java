public class loops {
    static void main() {
        for (int i = 5; i==5; i++){
            System.out.println("Angka ke-"+i);
        }

        int i = 0;
        while (i<5){
            System.out.println("Angka ke-"+i);
            i++;
        }

        int j = 0;
        do{
            System.out.println("Angka ke-"+j);
            j++;
        } while (j<5);
    }
}
