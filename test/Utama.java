package test;
class Utama {

    public static void main(String[] args) {

        Test3 o = new Test3();

        // Menjalankan methodA
        o.methodA();

        try {

            // Memanggil methodB yang menghasilkan ArithmeticException
            o.methodB();

        } catch (Exception e) {

            // Menangkap semua jenis exception
            System.out.println("Error di Method B");

        } finally {

            // Selalu dijalankan baik terjadi error maupun tidak
            System.out.println("Ini selalu dicetak");
        }
    }
}