public class Exception5 {
    public static void main(String[] args) {
        int bil = 10;

        // Blok try digunakan untuk menjalankan kode yang berpotensi menimbulkan error
        try {
            // Baris ini akan menghasilkan ArithmeticException
            // karena melakukan pembagian dengan nol
            System.out.println(bil / 0);
        }

        // Menangani error khusus pembagian dengan nol
        catch (ArithmeticException e) {
            System.out.println("Pesan error:");

            // Menampilkan pesan error, misalnya "/ by zero"
            System.out.println(e.getMessage());

            System.out.println("Info stack trace");

            // Menampilkan lokasi terjadinya error
            e.printStackTrace();

            // Menampilkan stack trace ke output console
            e.printStackTrace(System.out);
        }

        // Menangani semua jenis exception lainnya
        // Blok ini tidak dijalankan karena ArithmeticException
        // sudah ditangani oleh catch sebelumnya
        catch (Exception e) {
            System.out.println("Ini menghandle error yang terjadi");
        }
    }
}