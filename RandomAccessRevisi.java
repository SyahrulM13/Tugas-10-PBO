import java.io.*;

public class RandomAccessRevisi {

    public static void main(String[] args) {

        String bookList[] = { "Satu", "Dua", "Tiga" };
        int yearList[] = { 1920, 1230, 1940 };

        try {

            // Membuat atau membuka file books.txt
            RandomAccessFile books = new RandomAccessFile("books.txt", "rw");

            // Menulis data ke dalam file
            for (int i = 0; i < 3; i++) {
                books.writeUTF(bookList[i]);
                books.writeInt(yearList[i]);
            }

            // Mengembalikan posisi pointer ke awal file
            books.seek(0);

            // Membaca dua data pertama dari file
            System.out.println(books.readUTF() + " " + books.readInt());
            System.out.println(books.readUTF() + " " + books.readInt());

            // Menutup file
            books.close();

        } catch (IOException e) {

            // Menangani error yang berhubungan dengan operasi file
            System.out.println("Indeks melebihi batas");
        }

        // Tetap dijalankan setelah try-catch selesai
        System.out.println("test");
    }
}