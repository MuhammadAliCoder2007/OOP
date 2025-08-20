import java.util.*;

class MyDate {
  int month, day, year;
  String []months = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
  int[] lens = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
  
  public MyDate(String dat) {
   String []items = dat.split(" ");
   month = -1;
        
   for (int i = 0; i < 12; i++) {
         if (items[0].equalsIgnoreCase(months[i])) {
             month = i + 1;
             break;
            }
        }
   
   if (month == -1) {
    month = Integer.parseInt(items[0]); 
   }
   
   day = Integer.parseInt(items[1]); 
   year = Integer.parseInt(items[0]); 
  }
  public String toString() {
    return String.format("%s %d %d", months[month-1], day , year);
  }
  
  
  
  
}