public class Book {
    private String title;
    private String author;
    private String isbn;
    public String getISBN(){
        return isbn;
    }
    public String getAuthor(){
        return author;
    }
    private boolean isAvailable;

    public boolean getAvailability(){
        return isAvailable;
    }
    public void setAvailability(boolean b){
        isAvailable=b;
    }
    public String getTitle(){
        return title;
    }
    public Book(String title,String author, String isbn){
        this.title=title;
        this.author=author;
        this.isbn=isbn;
        this.isAvailable=true;
    }
    @Override
    public String toString(){
        return title +" by " + author + "| ISBN: " + isbn + " | " + (isAvailable?"Available":"Checked Out");
    }
}
