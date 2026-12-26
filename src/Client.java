import java.util.List;

public class Client {
    public static void main(String[] args) {
     Member goku = new Member("Goku" , "goku@email.com");
    Librarian vegeta = new Librarian("Vegeta" ,"vegeta@email.com" ,"EMP-007");
//
//     goku.displayDashboard();
//     vegeta.displayDashboard();
//
//     System.out.println("Member ID:    " + goku.getUserID());
//     System.out.println("Librarian ID: " + vegeta.getUserID());
//     System.out.println("Total Users:  " + User.getTotalUser());
//
//
        Member M2 = new Member("M2" , "M2@gmail.com");
       Book pride = new NovelBook("N-1" , "Pride and prejudice" , "Jane Austan" , "Romance");
//
//
//        pride.displayBookDetails();
//
//        System.out.println("Availabe? " + pride.isAvailabe());
//        System.out.println("Lend:     " + pride.lend(M2));
//        System.out.println("Availabe? " + pride.isAvailabe());
//        System.out.println("Lend:     " + pride.lend(M2));

        Book Alchemist = new TextBook("N-2" , "The Alchemist" , "Paulo Coelho" , "Fiction");

        LibraryManagementSystem LMS = new LibraryManagementSystem();
        LMS.addBook(pride);
        LMS.registeredUser(goku);
        LMS.registeredUser(vegeta);
        LMS.addBook(Alchemist);
        LMS.registeredUser(M2);

        LMS.displayAllBooks();
        LMS.displayAllUser();

        LMS.lending(M2,Alchemist);
        LMS.lending(goku,pride);
        LMS.lending(vegeta,Alchemist);

        System.out.println("Before return: " + Alchemist.isAvailabe());
        LMS.returnBook(M2 , Alchemist);
        System.out.println("After return: " + Alchemist.isAvailabe());

        List<Book> result = LMS.searchBooks("Alchemist");
        List<Book> result2 = LMS.searchBooks("Alchemist" , Booktype.TextBook);















    }
}
