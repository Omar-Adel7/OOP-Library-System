public class Magazine extends LibraryItem{
              // Atributes

    private int issueNumber;
             // Getter & Setter

    public int getIssueNumber() {
        return issueNumber;
    }
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }
              // Constractor
    public Magazine(String title, int issueNumber) {
        super(title);
        setIssueNumber(issueNumber);
    }
              // Overriding Methods
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

}
