public class ThrowExample2 {

    public static void main(String[] args) {

        // Blok try digunakan untuk menjalankan kode
        // yang berpotensi menghasilkan exception
        try {

            // Melempar exception secara manual
            // dengan pesan "Here's my Exception"
            throw new Exception("Here's my Exception");
        }

        // Menangani exception yang dilempar pada blok try
        catch (Exception e) {

            // Menampilkan bahwa exception berhasil ditangkap
            System.out.println("Caught Exception");

            // Menampilkan pesan exception saja
            System.out.println("e.getMessage(): " + e.getMessage());

            // Menampilkan nama class exception beserta pesannya
            System.out.println("e.toString(): " + e.toString());

            // Menampilkan informasi lengkap letak error (stack trace)
            System.out.println("e.printStackTrace():");
            e.printStackTrace();
        }
    }
}