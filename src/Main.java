public class Main{
    public static void main(String[] args) {
        Book hp=new Book("Harry Potter","J.K. Rowling","12345");
        Book c=new Book("Let Us C","Yashavant Kanetkar","13579");
        Book java=new Book("Let Us Java","Yashavant Kanetkar","24680");
//        System.out.println(hp);
//        System.out.println(c);
//        System.out.println(java);
        Library lib=new Library();
        lib.addBook(hp);
        lib.addBook(java);
        lib.addBook(c);
        System.out.println(lib.listBooks());
        lib.removeBook("24680");
        System.out.println(lib.searchBook("12345"));
        System.out.println(lib.listBooks());
//        System.out.println(lib.totalBooks());
//        System.out.println(lib.getTitle("12345"));
//        System.out.println(lib.availableBooks());
        Member m1=new Member("Prashansa",101);
        m1.displayMemberInfo();
    }
}