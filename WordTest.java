//class WordTest{
//  public static void main(String[]args){
//   GameWord wrd1 = new GameWord("TEHM");
//   
//   System.out.println(wrd1.reverse());
//   System.out.println(wrd1.anagram("SATIN"));
//   System.out.println(wrd1.pointValue(0,0,1));
//   System.out.println(wrd1.permutations());
//   System.out.println(wrd1);
//  }
//  
//}

import java.util.*;
public class WordTest{

 public static void main(String []args){
  GameWord gw = new GameWord("CAT");
  System.out.println(gw.reverse());         // tac  
  GameWord gw2 = new GameWord("ACT");
  GameWord gw3 = new GameWord("QUIZ");
  GameWord gw4 = new GameWord("LOOP");
  GameWord gw5 = new GameWord("LOPP");

  System.out.println(gw.anagram("ACT"));    // true
  System.out.println(gw.anagram(gw2));      // true
  System.out.println(gw.anagram(gw3));      // false
  
  System.out.println(gw3.pointValue(0, 0, GameWord.RIGHT));      // 96
  
  ArrayList<String> words = gw.permutations();
  System.out.println(words);       // [CAT, CTA, ACT, ATC, TCA, TAC] 
  
  System.out.println(gw);       // CAT
  System.out.println(gw4.anagram(gw5));      // false
  
 }

}