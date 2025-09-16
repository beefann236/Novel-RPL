// Novel.java
public class novel {
    // fields
    private int ISBN;
    private String title;
    private String author;
    private String genre;
    private double price;

    // konstruktor penuh
    public novel(int ISBN, String title, String author, String genre, double price) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    // konstruktor kosong (opsional)
    public novel() {
        this(0, "Unknown", "Unknown", "Unknown", 0.0);
    }

    // getter dan setter
    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // method display sesuai UML: tampilkan detail novel
    public void display() {
        System.out.println("=== Detail Novel ===");
        System.out.println("ISBN   : " + ISBN);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Genre  : " + genre);
        System.out.printf("Price  : Rp %.2f%n", price);
    }

    // override toString untuk kemudahan debug
    @Override
    public String toString() {
        return "Novel{" +
                "ISBN=" + ISBN +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", price=" + price +
                '}';
    }
}
