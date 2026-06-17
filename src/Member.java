import java.util.*;

public class Member {
    private String name;
    private String memberId;
    private ArrayList<Book> borrowedBooks;
    public Member(String name,String memberId){
        this.name=name;
        this.memberId=memberId;
        this.borrowedBooks=new ArrayList<>();
    }
    @Override
    public String toString(){
        return "Member Name : "+name+" | id : "+memberId+" | Borrowed Books : "+borrowedBooks.size();
    }
    public String getName(){
        return name;
    }
    public String getMemberId(){
        return memberId;
    }
    public ArrayList<Book> getBorrowedBooks(){
        return borrowedBooks;
    }
    public void borrowBooks(Book book){
        borrowedBooks.add(book);
    }
    public void returnBooks(Book book){
        borrowedBooks.remove(book);
    }
}
