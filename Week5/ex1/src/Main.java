//Exercise 1 Constructors

public class Main {
    public static void main(String[] args){
        Book emptyBook = new Book();
        Book filledBook = new Book("Mistborn", "Brandon Sanderson", 2005);

        System.out.println("Empty book: " + emptyBook.getTitle() + ", " + emptyBook.getAuthor() + ", " + emptyBook.getYear());
        System.out.println("Filled book: " + filledBook.getTitle() + ", " + filledBook.getAuthor() + ", " + filledBook.getYear());
    }
}
