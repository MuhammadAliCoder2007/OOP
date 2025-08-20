// Swing1.java
//Mr. Mckenzie

//Graphics in JAVA
/* AWT - Abstract Windsowing Template
 *      - GUI framework to make business applications
 * Swing - A lightwegight framework built on AWT.
 *        - WRITTEN IN JAVA
 *        - You can tell you are using a swing component because it will start
 *          with a j. e.g. Window == AWT, JWINDOW == Swing
 * JaVaFX
 * - Newest Framework, but didnt fully catch on.
 * libGDX - collection of free 3rd party  graphics extension.
 * */

import javax.swing.*;

class Swing1 extends JFrame{ 
 
  public Swing1() {
    super("Swing Example");
    setSize(800,600);
    
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
  }
  
  public static void main(String[]args) {
    Swing1  eg1 = new Swing1(); 
    eg1.setTitle("Hello");
  }
}