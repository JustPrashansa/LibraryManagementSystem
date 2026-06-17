import java.util.*;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library(){
        books =new ArrayList<>();
        members=new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
    }
    public void removeBook(String isbn){
        Iterator<Book> iterator=books.iterator();
        Book book=searchBook(isbn);
        if(book==null){
            System.out.println("Book not found!!!");
            return;
        }
        if(!book.getAvailability()){
            System.out.println("Book is currently issued!!!");
            return;
        }
        while(iterator.hasNext()){
            Book currBook=iterator.next();
            if(currBook.getISBN().equals(isbn)){
                iterator.remove();
                System.out.println("Book removed Successfully!!!");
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

    public void registerMember(Member member){
        members.add(member);
    }

    public Member findMember(String memberId){
        for(Member member:members){
            if(member.getMemberId().equals(memberId)){
                return member;
            }
        }
        return null;
    }

    public void issueBook(String isbn,String memberId){
        Member member=findMember(memberId);
        if(member==null) {
            System.out.println("Member not found");
            return;
        }
        Book book=searchBook(isbn);
        if(book==null){
            System.out.println("Book not found");
            return;
        }
        if(!book.getAvailability()){
            System.out.println("Book already issued");
            return;
        }
        member.borrowBooks(book);
        book.setAvailability(false);
        System.out.println("Book borrowed successfully!!!");
    }

    public void returnBook(String isbn,String memberId){
        Member member=findMember(memberId);
        Book book=searchBook(isbn);
        if(member==null) {
            System.out.println("Member not found");
            return;
        }
        if(book==null){
            System.out.println("Book not found");
            return;
        }
        member.returnBooks(book);
        book.setAvailability(true);
        System.out.println("Book returned successfully!!!");
    }

    public ArrayList<Book> listBooks(){
        return books;
    }
}
