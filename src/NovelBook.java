public class NovelBook extends  Book{
    private String genre;

    public NovelBook (String isbn , String title , String author , String genre){
        super(isbn , title , author, Booktype.NovalBook);
        this.genre = genre;

    }


    @Override
    public void displayBookDetails() {

        System.out.println("TextBook | Title: " + getTitle()
        + " | Author: " + getAuthor()
        + " | genre: " + genre
        + " | Booktype: " + getType());

    }
}
