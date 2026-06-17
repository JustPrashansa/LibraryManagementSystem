import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Library library=new Library();

        while(true){
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. List All Books");
            System.out.println("5. List Available Books");
            System.out.println("6. Register Member");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter Title: ");
                    String title=sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author=sc.nextLine();

                    System.out.print("Enter ISBN: ");
                    library.addBook(book);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter ISBN of book to remove: ");
                    isbn=sc.nextLine();
                    library.removeBook(isbn);
                    break;

                case 3:
                    System.out.print("Enter ISBN to search: ");
                    isbn=sc.nextLine();

                    Book foundBook=library.searchBook(isbn);

                    if(foundBook!=null){
                        System.out.println(foundBook);
                    }
                    else{
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    ArrayList<Book> books=library.listBooks();

                    if(books.isEmpty()){
                        System.out.println("No books available.");
                    }
                    else{
                        for(Book b:books){
                            System.out.println(b);
                        }
                    }
                    break;

                case 5:
                    ArrayList<Book> availableBooks=library.availableBooks();

                    if(availableBooks.isEmpty()){
                        System.out.println("No available books.");
                    }
                    else{
                        for(Book b:availableBooks){
                            System.out.println(b);
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Member Name: ");
                    String memberName=sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    String memberId=sc.nextLine();

                    Member member=new Member(memberName,memberId);
                    library.registerMember(member);

                    System.out.println("Member registered successfully!");
                    break;

                case 7:
                    System.out.print("Enter ISBN: ");
                    isbn=sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    memberId=sc.nextLine();

                    library.issueBook(isbn,memberId);
                    break;

                case 8:
                    System.out.print("Enter ISBN: ");
                    isbn=sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    memberId=sc.nextLine();

                    library.returnBook(isbn,memberId);
                    break;

                case 9:
                    System.out.println("Thank you for using the Library Management System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}


