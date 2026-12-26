import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LibraryManagementSystem {
    private List<User> registeredUser = new ArrayList<>();
    private List<Book> bookInventory = new ArrayList<>();

    public void addBook(Book book){
        bookInventory.add(book);
    }

    public void registeredUser(User user){
        registeredUser.add(user);
    }

    public List<Book> searchBooks(String criteria){
        List<Book> result = new ArrayList<>();

        for(Book book : bookInventory){
            if( book.getTitle() != null && book.getTitle().contains(criteria) || book.getTitle() != null && book.getAuthor().contains(criteria)){
                result.add(book);
            }
        }

        return result;
    }


    public List<Book> searchBooks(String criteria , Booktype type){
        List<Book> result = new ArrayList<>();

        for(Book book : bookInventory){
            if((book.getTitle() != null && book.getTitle().contains(criteria) || book.getTitle() != null && book.getAuthor().contains(criteria)) && book.getType() == type){
                result.add(book);
            }

        }

        return result;
    }

    public void displayAllBooks(){
        for(Book book : bookInventory){
            book.displayBookDetails();
        }
    }

    public void displayAllUser(){
        for(User user : registeredUser){
            user.displayDashboard();
        }
    }

    public void lending(User user , Book book){
        boolean sucess = book.lend(user);

        if(sucess){
            if(user instanceof Member member){
                member.incrementBorrowcount();
            }

            System.out.println("Book lent Successfully!");
        }
        else{
            System.out.println("Book lent failed! ");
        }
    }

    public void returnBook(User user , Book book){
      if(!book.isAvailabe()){
          book.returnItem(user);

          if(user instanceof Member member){
              member.decrementBorrowcount();
          }

          System.out.println("Book return successfully");
      }
      else{
          System.out.println("This book was not borrowed!");
      }
    }




}
