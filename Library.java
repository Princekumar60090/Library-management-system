import java.util.*;

public class Library {
    private List<Book> books=new ArrayList<>();
    private List <Member>members=new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
        System.out.println("Book added: "+book.getTitle());
    }
    public void addMember(Member member){
        members.add(member);
        System.out.println("Member added: "+member.getName());
    }
    public void showAllBooks(){
        if(books.isEmpty()){
            System.out.println("No book available");
        }
        else {
            System.out.println(books);
        }
    }
    public void showAllMembers(){
        if(members.isEmpty()){
            System.out.println("No memeber available");
        }
        else {
            System.out.println(members);
        }
    }


    public void issueBook(int bookId, int memberId){
          Book bookToIssue=null;
          Member member=null;

          for(Book b:books){
              if(b.getId()==bookId){
                  bookToIssue=b;
                  break;
              }
          }

          for(Member m:members){
              if(m.getMemberid()==memberId){
                   member=m;
                   break;
              }
          }

          if(bookToIssue==null){
              System.out.println("Book not found");
              return ;
          }

          if(member==null){
              System.out.println("Member not found");
              return;
          }

          if(bookToIssue.isIssued()){
              System.out.println("Book is already issued!");
              return;
          }

          bookToIssue.setIssued(true);
          member.addBook(bookToIssue);
        System.out.println("Book issued: "+bookToIssue.getTitle()+" to "+member.getName());
    }


    public void returnBook(int bookId, int memberId){
        Book bookToReturn=null;
        Member member=null;
        for(Book b:books){
            if(b.getId()==bookId){
                bookToReturn=b;
                break;
            }
        }

        if(bookToReturn==null){
            System.out.println("This method has not issued that book.");
            return;
        }

        for(Member m:members){
            if(m.getMemberid()==memberId){
                member=m;
                break;
            }
        }

         if(member==null){
             System.out.println("Member not found!");
             return;
         }

         bookToReturn.setIssued(false);
         members.remove(bookToReturn);
        System.out.println("Book returned: "+bookToReturn.getTitle());

    }


}
