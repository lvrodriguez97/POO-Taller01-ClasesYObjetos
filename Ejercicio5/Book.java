public class Book {
    private Author author;
    private String name;
    private int id;

    public Book(String name, int id, Author author){
        this.name = name;
        this.id = id;
        this.author = author;
        
    }
    public Author getAuthor(){
        return author;
    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }
}
