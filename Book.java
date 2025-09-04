public class Book {
    private int id;
    private String title;
    private String author;
    boolean isIssued;

    public Book(int id, String title, String author){
         this.id=id;
         this.title=title;
         this.author=author;
    }

    //getters
    public int getId(){
        return id;

    }

    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }

    public boolean isIssued(){
        return isIssued;
    }

    // setters
    public void setIssued(boolean issued){
        this.isIssued=issued;
    }

    // toString() method
    @Override
    public String toString(){
        return "Book[id=" + id + ", title="+ title + ", author=" + author+ ", issued="+ isIssued+ "]";
    }


}
