public class ThrowExample {

    static void demo() {

        // Membuat objek exception bertipe NullPointerException
        NullPointerException t;

        // Memberikan pesan pada exception
        t = new NullPointerException("Coba Throw");

        // Melempar exception secara manual
        throw t;

        // Baris di bawah ini tidak akan pernah dijalankan
        // karena program sudah berhenti di throw
        // System.out.println("Ini tidak lagi dicetak");
    }

    public static void main(String[] args) {

        // Blok try digunakan untuk menjalankan kode
        // yang berpotensi menghasilkan exception
        try {
            demo();

            // Baris ini tidak akan dijalankan karena
            // demo() selalu melempar exception
            System.out.println("Selesai");
        }

        // Menangani exception yang dilempar oleh method demo()
        catch (NullPointerException e) {

            // Menampilkan pesan error beserta isi exception
            System.out.println("Ada pesan error: " + e);
        }
    }
}