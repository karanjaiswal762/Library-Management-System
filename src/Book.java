public abstract class Book implements Lendable {

    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;
    private Booktype type;


    public Book(){
        this.isAvailable = true;
    }

    public Book(String isbn , String title, String author, Booktype type){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.type = type;
    }

    public Book(Book object){
        this.isbn = object.isbn;
        this.title = object.title;
        this.author = object.author;
        this.isAvailable = true;
    }

    @Override
    public boolean lend(User user) {
        if(isAvailable && user.canBorrowBooks()){
               isAvailable = false;
               return true;
        }
        return false;
    }

    @Override
    public void returnItem(User user) {
        isAvailable = true;

    }

    @Override
    public boolean isAvailabe(){
        return isAvailable;

    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Booktype getType() {
        return type;
    }

    public void setType(Booktype type) {
        this.type = type;
    }

    public abstract void displayBookDetails();




}
