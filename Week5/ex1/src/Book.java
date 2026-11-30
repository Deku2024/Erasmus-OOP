public class Book {
    private String title;
    private String author;
    private int year;

    public Book(){
        this.title = "Jhon";
        this.author = "Doe";
        this.year = -1;
    }

    public Book(String title, String author, int year){
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle(){
        String out = this.title;
        return out; 
    }

    public String getAuthor(){
        String out = this.author;
        return out;
    }

    public int getYear(){
        int out = this.year;
        return out;
    }
}
