import java.util.*;

public class Library {
    private ArrayList<Book> books;

    public Library(){
        books =new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
    }
    public void removeBook(String isbn){
        Iterator<Book> iterator=books.iterator();
        while(iterator.hasNext()){
            Book book=iterator.next();
            if(book.getISBN().equals(isbn)){
                iterator.remove();
                break;
            }
        }
    }
    public Book searchBook(String isbn){
        for(Book book: books){
            if(book.getISBN().equals(isbn)){
                return book;
            }
        }
        return null;
    }
    public String getTitle(String isbn){
        Book book=searchBook(isbn);
        if(book==null){
            return null;
        }
        return book.getTitle();
    }
    public int totalBooks(){
        return books.size();
    }
    public ArrayList<Book> availableBooks(){
        ArrayList<Book> li=new ArrayList<>();
        Iterator<Book> iterator=books.iterator();
        while(iterator.hasNext()){
            Book book=iterator.next();
            if(book.getAvailability()){
                li.add(book);
            }
        }
        return li;
    }

    public void issueBook(String isbn,int memberId){

    }

    public void returnBook(String isbn,int memberId){

    }

    public ArrayList<Book> listBooks(){
        return books;
    }
}
