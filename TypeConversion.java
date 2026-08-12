public class TypeConversion {
    static void main() {
        // widening (otomatis)
        byte umur = 12;
        short angkaShort = umur;
        int angkaInt = angkaShort;

        //narrowing
        short angkaShort2 = 135;
        byte angkaByte = (byte) angkaShort2;
        System.out.println("angka Byte "+ angkaByte);

        //untuk narrowing ketika menyentuh batas atas maka akan menjadi mines
    }
}
