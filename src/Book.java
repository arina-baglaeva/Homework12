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
    public boolean equals(Object other) {
        if (this.getClass() != other.getClass() && other != null)
            return false;
        Book nameOther = (Book) other;
        return nameOfBook.equals(nameOther.nameOfBook)
                && author.equals(nameOther.author)
                && yearOfPublished == nameOther.yearOfPublished;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(nameOfBook, author, yearOfPublished);
    }

    @Override
    public String toString() {
        return "Название произведения: " + nameOfBook + " \nАвтор: " + author + " \nГод издания: " + yearOfPublished;
    }


}
