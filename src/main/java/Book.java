public class Book implements Comparable<Book> {

    public Book(String title, String author, int pages, double price) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.price = price;

    }

    @Override
    public int compareTo(Book other) {
        return title.compareToIgnoreCase(other.title);
    }

    private String title;
    private String author;
    private int pages;
    private double price;

    @Override
    public String toString() {
        return title + ";" + author + ";" + pages + ";" + price;
    }

    public String getName() {
        return title;
    }

    public void setName(String name) {
        this.title = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


}



