import java.security.InvalidParameterException;
import java.util.LinkedList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Author> authors;
    private List<Reservation> reservations;
    private List<Customer> customers;

    public Library(){
        books = new LinkedList<>();
        authors = new LinkedList<>();
    }

    private Author findAuthorById(int authorId){
        for(Author author: authors){
            if(author.getId() == authorId){
                return author;
            }
            return null;
        }
    }

    public void addAuthor(String name, int id){
        Author author = findAuthorById(id);
        if(author == null){ //Author doesn't exists in the colection
            authors.add(new Author(name, id));
        }else{
            throw new IllegalArgumentException("El autor con id: "+id+
            " ya está agregado en la colección");
        }
    }


    public void addBook(int bookId, String name, Author author){
        Book book = findBookById(bookId);
        if(book == null){ //Book doesn't exists in the colection
            books.add(new Book (name, bookId, author));
        }else{
            throw new IllegalArgumentException("El libro con ID: "+bookId+
                " Ya está registrado en la colección"
            );
        }
    }

    private Book findBookById(int id){
        for(Book book:books){
            if(book.getId()==id){
                return book;
            }
            return null;
        }
    }

    public void addToColection(String bookName, String authorName, int bookId, int authorId){
        addAuthor(authorName, authorId);
        addBook(bookId, authorName, null);
    }
}

