public class TextBook extends Book {


        private String subject;
        private int edition;

        public TextBook(String s, String theAlchemist, String pauloCoelho, String string){
            super();
        }

        public TextBook(String isbn , String title, String author , String subject , int edition){

            super(isbn , title , author , Booktype.TextBook);
            this.subject = subject;
            this.edition = edition;

        }

        @Override
        public void displayBookDetails() {
            System.out.println("TextBook | Title: " + getTitle()
            + " | Author: " + getAuthor()
            + " | Subject: " + subject
            + " | Edition: " + edition
            + " | Booktype " + getType());
        }

}
