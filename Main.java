public class Main{

    public static void main (String[] args){
        Turtle t = new Turtle();
        t.start();  // wait for the Turtle to be ready to draw stuff

    /*
      THIS IS WHERE YOU RUN YOUR LOGO-LIKE CODE
    e.g.*/
        t.polygon(8,80);
        t.penUp();
        t.turn(60);
        t.forward(90);
        t.penDown();
        t.square(100); 
        t.turn(60);
        t.dashedLine(92);

    }
}