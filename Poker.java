import java.util.*;

public class Poker{

    public static void main(String[] args) {
  Deck deck = new Deck();
  for(int i=1; i<=10; i++){     
   ArrayList<Card>player = deck.deal(3);
   ArrayList<Card>computer = deck.deal(3);
   
   System.out.println("\nGame "+i+":");
   System.out.println("------------");
   System.out.println("Player has: " + player);
   showHand(player);
   System.out.println("Computer has: " + computer);
   showHand(computer);
   
   if(evaluateHand(computer) > evaluateHand(player)){
    System.out.println("Computer Wins!");
   }
   else if(evaluateHand(player) > evaluateHand(computer)){
    System.out.println("Player Wins!");
   }
   else{
    System.out.println("Its a tie.");
   }
  }
  
    }

 public static boolean threeKind(ArrayList<Card>hand){
  return hand.get(0).getVal() == hand.get(1).getVal()  && hand.get(1).getVal() == hand.get(2).getVal(); 
 }

 public static void showHand(ArrayList<Card>hand){
  String []hands={"High Card","Pair","Flush","Straight","Three of a kind","Straight Flush"};
  System.out.println(hands[evaluateHand(hand)]);
 }

 public static int evaluateHand(ArrayList<Card>hand){
   
  boolean isPair = false;
  boolean isSuit = false;
  if (value[0] == value[1] || value[1]==value[2] || value[0]==value[2]) {
    isPair = true;
  }
  if (suit[0] ==suit[1] && suit[1]==suit[2] && suit[0]==suit[2]) {
    isSuit = true;
  }
  if(threeKind(hand)){
   return 4;
  }else if(isPair ==true) {
    return 1;
  }
  else{
   return 0;
  }  
 }
}

class Deck{
 private ArrayList<Card>cards;
 
 public Deck(){
  init();
 }

 public void init(){
  cards = new ArrayList<Card>();
  for(int i = 0; i<52; i++){
   cards.add(new Card(i));
  }
 }

 public ArrayList<Card>deal(int n){
  if(n>cards.size()){
   init();
  }
  ArrayList<Card>ans = new ArrayList<Card>(cards.subList(0,n));
  cards.removeAll(ans);
  return ans;
 }
}

class Card{
 private int val, suit;
 
 public Card(int n){
  val = n%13+1;
  suit = n/13;
 }
 
 public int getVal(){
  return val;
 }
 public int getSuit(){
  return suit;
 }
 
 
 
 
 
 
}