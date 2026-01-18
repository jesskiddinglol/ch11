

public class Date
{
    
    private int year;
    private int month;
    private int day;
    
    public Date() {
        year = 2008;
        day = 31;
        month = 10;
    }
    
    public Date (int y, int m, int d) {
        year = y;
        month = m;
        day= d;
    }
    
    public String toString () {
        return ("My Birthday is: " + month + "/" + day + "/" + year);
    }
    
  
}