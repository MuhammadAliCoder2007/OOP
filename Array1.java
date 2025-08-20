import java.util.*;

class Array1 {
  public static void main(String[]args) {
    ArrayList<String> animals = new ArrayList<>();

    
    animals.add("Cat");
    animals.add("Dog");
    animals.add("Moose");
    
    System.out.println(animals.get(0).toUpperCase());
    
    
    ArrayList<Integer>nums = new ArrayList<Integer>();
    
    nums.add(34); // autoboxing - when we use a primative type, but an
                  // object is required, it will automayically convert 
    System.out.println(nums.get(0)*10);
    // unboxing  - convert from Integer to int
  }
  
  
  
  
  
  
  
}