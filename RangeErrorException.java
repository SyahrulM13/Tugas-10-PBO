public class RangeErrorException extends Throwable {

    // Konstruktor untuk menerima pesan error
    public RangeErrorException(String s) {
        super(s);
    }

    public static void main(String[] args) {

        int position = 1;

        try {

            // Jika posisi lebih dari 0, lempar exception
            if (position > 0) {
                throw new RangeErrorException("Position " + position);
            }

        } catch (RangeErrorException e) {

            // Menangkap exception yang dilempar
            System.out.println("Range error: " + e.getMessage());
        }

        // Tetap dijalankan setelah exception ditangani
        System.out.println("This is the last program.");
    }
}