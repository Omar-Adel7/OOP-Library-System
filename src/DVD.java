public class DVD extends LibraryItem{
         // Atributes
    private int runtimeMinutes;
         // Getter & Setter
    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
        if(runtimeMinutes <= 0){
            throw new IllegalArgumentException("must be greater than 0");
        }
        this.runtimeMinutes = runtimeMinutes;
    }
       // Constractor

    public DVD(String title, int runtimeMinutes) {
        super(title);
        setRuntimeMinutes(runtimeMinutes);
    }
       // Overriding Methods
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }

    @Override
    public String getType() {
        return "DVD";
    }
}
