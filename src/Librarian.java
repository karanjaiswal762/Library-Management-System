import java.awt.print.Book;

public class Librarian extends User {
    private String employeeNumber;

    public Librarian(String name , String ConactInfo , String employeeNumber){
        super(name , ConactInfo);
        this.employeeNumber = employeeNumber;
    }
    @Override
    public void displayDashboard() {
        System.out.println("--- Librarain Dashboard ---");
        System.out.println("Name = " + getName());
        System.out.println("Employee # : " + employeeNumber);
    }

    @Override
    public boolean canBorrowBooks() {
        return true;
    }

    // Later to complete function
    public void  addNewBook(Book book){
        /*implementation Later */
    }

    public void removeBook(Book book){
        /* implementation later */
    }


}
