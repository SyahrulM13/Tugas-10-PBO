class Propagate {

    public static void main(String[] args) {

        try {

            // Memanggil method reverse
            System.out.println(reverse(""));

        } catch (Exception e) {

            // Akan dijalankan jika method reverse melempar exception
            System.out.println("The String was blank");

        } finally {

            // Selalu dijalankan baik terjadi exception maupun tidak
            System.out.println("All done");
        }
    }

    public static String reverse(String s) throws Exception {

        // Jika string kosong, lempar exception
        if (s.length() == 0) {
            throw new Exception();
        }

        // Membalik isi string
        String reverseStr = "";

        for (int i = s.length() - 1; i >= 0; --i) {
            reverseStr += s.charAt(i);
        }

        return reverseStr;
    }
}