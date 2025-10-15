public class Book {
    private String nameOfBook;
    private Author author;
    private int yearOfPublished;

    public Book(String nameOfBook, Author author, int yearOfPublished) {
        this.nameOfBook = nameOfBook;
        this.author = author;
        this.yearOfPublished = yearOfPublished;
    }

    public String getNameOfBook() {
        return nameOfBook;
    }

    public Author getAuthor() {
        return author;
    }

    public int getYearOfPublished() {
        return yearOfPublished;
    }

    public void setYearOfPublished(int value) {
        this.yearOfPublished = value;
    }

    @Override
    public String toString() {
        return "Название произведения: " + nameOfBook + " \nАвтор: " + author + " \nГод издания: " + yearOfPublished;
    }


}
