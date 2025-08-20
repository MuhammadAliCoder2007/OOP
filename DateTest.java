public class DateTest {
    public static void main(String[] args) {
        MyDate d1 = new MyDate("SEP 23 1970");  
        MyDate d2 = new MyDate("10 5 1970");
        MyDate d3 = new MyDate("3 27 2025");
        System.out.println(d1.between(d2));
        System.out.println(d1.between(d3));
        
    }
 
}