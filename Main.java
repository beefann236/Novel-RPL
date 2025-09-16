// Main.java (contoh penggunaan)
public class Main {
    public static void main(String[] args) {
        // buat objek Novel
        novel n1 = new novel(12345678, "Laskar Pelangi", "Andrea Hirata", "Drama", 85000.0);
        novel n2 = new novel(87654321, "Bumi Manusia", "Pramoedya Ananta Toer", "Sejarah", 95000.0);

        // tampilkan menggunakan display()
        n1.display();
        System.out.println(); // baris kosong
        n2.display();

        // contoh pakai setter/getter
        novel n3 = new novel();
        n3.setISBN(11223344);
        n3.setTitle("Contoh Novel");
        n3.setAuthor("Penulis X");
        n3.setGenre("Fiksi");
        n3.setPrice(50000);
        System.out.println();
        n3.display();

        // contoh toString()
        System.out.println();
        System.out.println("toString: " + n1);
    }
}