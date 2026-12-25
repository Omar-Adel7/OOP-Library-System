abstract public class LibraryItem {
                 // Atributes
    private String id;
    private String title;
    private boolean borrowed;
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

                // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {           // title getter
        return title;
    }

    public void setTitle(String title) {            // title setter
        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
        this.title = title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

//    public void setBorrowed(boolean borrowed) {
//        this.borrowed = borrowed;
//    }

    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public static void setTotalItemsCreated(int totalItemsCreated) {
        LibraryItem.totalItemsCreated = totalItemsCreated;
    }

    public static int getNextNumber() {
        return nextNumber;
    }

    public static void setNextNumber(int nextNumber) {
        LibraryItem.nextNumber = nextNumber;
    }

              // Constractor
    public LibraryItem(String title) {
        setTitle(title);
        totalItemsCreated++;
        this.id = "ITEM-" + nextNumber;
        nextNumber++;
        this.borrowed = false;
    }


    public void markBorrowed() {          //Setter
        this.borrowed = true;
    }

    public void markReturned() {         // Setter
        this.borrowed = false;
    }

                // Methods
    public void displayInfo() {
        System.out.println(getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days | "
                + (isBorrowed() ? "OUT" : "available"));
    }

    public abstract int getLoanPeriodDays();  // how many days this item can be
    public abstract String getType();  // "Book", "Magazine", or "DVD"


}
