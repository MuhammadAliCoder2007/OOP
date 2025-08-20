import java.util.*;

class Elevator{
 int maxFloor;
 int []calls;
 int floor;
 public static final int STOP = 0, UP = 1, DOWN = -1;
 int direction = 0;
 
 public Elevator(int max){
  maxFloor = max;
  calls = new int[max+1];
  floor = 2;
 } 
 
 public int getFloor(){
  return floor;
 }
 
 public void display(){
  System.out.println(Arrays.toString(calls));
  System.out.printf("%" + (floor*3 + 1) +"sE\n", "");  
 }
 public void request(int n){
  if(n>=0 && n<=maxFloor){
   calls[n]++;
  }
 }
 
 private boolean up(){
  for(int i = floor+1; i<=maxFloor; i++){
   if(calls[i] > 0){
    return true;
   }
  }
  return false;
 }

 private boolean down(){
  for(int i = floor-1; i>=0; i--){
   if(calls[i] > 0){
    return true;
   }
  }
  return false;
 }
 
 public void move(){
  if(calls[floor]>0){
   calls[floor] = 0;
  }
  else{
   if(direction == UP && !up()){
    direction = STOP;
   }
   if(direction == DOWN && !down()){
    direction = STOP;
   }
   floor += direction;
  }
  if(direction == STOP){
   if(up()){
    direction = UP;
   }
   if(down()){
    direction = DOWN;
   }
  }
 }
 
}
        