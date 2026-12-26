public abstract class User {
    private static int idcounter = 0;
    private static int TotalUser = 0;
    private final String userID;
    private String name;
    private String contactInfo;


    public static String generateUniqueId(){
        return "U-" + (++idcounter);
    }


    public String getUserID() {
        return userID;
    }

    public static int getTotalUser() {
        return TotalUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public User(){
        this.userID = generateUniqueId();
        TotalUser++;

    }

    public User(String name , String contactInfo ){
        this.userID = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
        TotalUser++;
    }

    public  User(User object){
        this.userID = generateUniqueId();
        this.name  = object.name;
        this.contactInfo = object.contactInfo;
        TotalUser++;
    }

    public abstract void displayDashboard();
    public abstract  boolean canBorrowBooks();







}
