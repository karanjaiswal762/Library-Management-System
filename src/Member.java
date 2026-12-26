public class Member extends User{
    private int borrowedBookCount;
    private final int MAX_BORROW_LIMIT = 5;

    public Member(){
        super();
        this.borrowedBookCount = 0;
    }

    public  Member(String name , String ContactInfo){
        super(name , ContactInfo);
        this.borrowedBookCount = 0;
    }

    @Override
    public void displayDashboard(){
        System.out.println("----Member Dashboard----");
        System.out.println("Name :" + getName());
        System.out.println("Book Borrowed :" + borrowedBookCount);
    }



    @Override
    public boolean canBorrowBooks() {
        return borrowedBookCount < MAX_BORROW_LIMIT;
    }

    public void incrementBorrowcount(){
        borrowedBookCount++;
    }

    public void decrementBorrowcount(){
        borrowedBookCount--;
    }


    public int getBorrowedBookCount() {
        return borrowedBookCount;
    }
}
