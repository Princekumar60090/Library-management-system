import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Library library=new Library();
        Scanner sc=new Scanner(System.in);
       while(true){
           System.out.println("\n ---Library Menu ---");
           System.out.println("1. Add Book");
           System.out.println("2. Add Member");
           System.out.println("3. Show All Books");
           System.out.println("4. Show All Members");
           System.out.println("5. Issue Book");
           System.out.println("6. Return Book");
           System.out.println("7. Exit");
           System.out.println("Enter choice: ");

           int choice = sc.nextInt();
           sc.nextLine();


           switch(choice){
               case 1:
                   System.out.println("Enter book id: ");
                   int id=sc.nextInt();
                   sc.nextLine();
                   System.out.println("Enter Title :");
                   String title=sc.nextLine();

                   System.out.println("Enter Author: ");
                   String author=sc.nextLine();
                    Book book =new Book(id,title,author);
                    library.addBook(book);
                    break;


               case 2:
                   System.out.println("Enter Member id: ");
                   int memberid=sc.nextInt();
                   sc.nextLine();

                   System.out.println("Enter Member name: ");
                   String membername=sc.nextLine();

                   Member member=new Member(memberid,membername);
                   library.addMember(member);
                   break;


               case 3:
                   library.showAllBooks();
                   break;

               case 4:
                   library.showAllMembers();
                   break;

               case 5:
                   System.out.println("Enter book id: ");
                   int bookId=sc.nextInt();
                   System.out.println("Enter member id: ");
                   int memberId=sc.nextInt();
                   library.issueBook(bookId,memberId);
                   break;


               case 6:
                   System.out.println("Enter book id: ");
                   int retrunBookId=sc.nextInt();
                   System.out.println("Enter member id: ");
                   int returnMemberId=sc.nextInt();
                   library.returnBook(retrunBookId,returnMemberId);
                   break;


               case 7:
                   System.out.println("Existing");
                   sc.close();
                   return;

               default:
                   System.out.println("Invalid choice! try Again.");

           }


       }


    }
}
