package test;
import java.io.*;

public class Test3 {

    public void methodA() {
        System.out.println("Method A");
    }

    // Method ini mendeklarasikan throws IOException
    public void methodB() throws IOException {

        // Akan terjadi ArithmeticException karena dibagi 0
        System.out.println(20 / 0);

        // Baris ini tidak akan dijalankan
        System.out.println("Method B");
    }
}

class Utama {

    public static void main(String[] args) throws IOException {

        Test3 c = new Test3();

        // Memanggil methodA
        c.methodA();

        // Memanggil methodB
        // Exception akan diteruskan ke JVM karena main juga menggunakan throws
        c.methodB();
    }
}