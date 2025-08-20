class RoboTest{
 
  public static void main(String[]args){
    MyRobot rob = new MyRobot();
    MyRobot roberta = new MyRobot(100, 50, 45);
    rob.turn(-20);
    System.out.println(rob);
    roberta.advance(100);
    System.out.println(roberta);
  }
}


public class MyRobot{
 private double x, y, heading;
 
 public MyRobot(double xx, double yy, double h){
  x = xx;
  y = yy;
  heading = h;
 }
 
 public MyRobot(){
  this(0,0,0);
 }
 
 public void turn(double a){
  heading = ((heading + a) % 360 + 360) % 360;
 }
 
 public void advance(double dist){
  x += dist * Math.cos(Math.toRadians(heading));
  y += dist * Math.sin(Math.toRadians(heading));
 }
 
 @Override
 public String toString(){
  return String.format("X: %.1f Y: %.1f Heading: %.1f", x, y, heading);
 }
 
 
}