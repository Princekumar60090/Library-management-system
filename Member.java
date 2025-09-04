import java.util.*;
public class Member {
    private int memberid;
    private String name;
    List<Book>issuedBooks;

    public Member(int memberid,String name){
        this.memberid=memberid;
        this.name=name;
        issuedBooks=new ArrayList<>();
    }

    public int getMemberid(){
        return memberid;
    }

    public String getName(){
        return name;
    }

    public List<Book> getIssuedBooks(){
        return issuedBooks;
    }

    public void addBook(Book book){
        issuedBooks.add(book);
    }

    @Override
    public String toString(){
        return "[Member[id=" + memberid +", name="+ name + ", issuedbooks="+ issuedBooks.size()+"]";
    }
}


