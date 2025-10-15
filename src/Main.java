public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Корней", "Чуковский");
        Author author2 = new Author("Агния", "Барто");
        Book book1 = new Book("Муха-цокотуха", author1, 1918);
        Book book2 = new Book("Медвежонок невежа", author2, 1955);
        book1.setYearOfPublished(1923);
        System.out.println(book1);
        System.out.println();
        System.out.println(book2);
        if(book1.equals(book2)){
            System.out.println("\nЭто одна и та же книга!");
        }
        else{
            System.out.println("\nЭто разные книги, пупупу...");
        }
    }
}