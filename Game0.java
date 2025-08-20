import javax.swing.*; 
import java.awt.event.*; 
import java.awt.*;  
         
class Game0 extends JFrame {
 GamePanel game;
 
    public Game0 (){
     super("Basic Game Example");
        
     game = new GamePanel();
     add(game);
     pack();   // Set size of JFame == size of stuff on it.
     
  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setVisible(true);
    }
    
    public static void main(String [] args){
     Game0 eg1 = new Game0();
    }
}

class GamePanel extends JPanel implements ActionListener{
 int x = 100;
 Timer timer;
 
 public GamePanel(){
  setPreferredSize(new Dimension(800, 600));
  timer = new Timer(10, this);
  timer.start();
 }
 
 @Override
 public void actionPerformed(ActionEvent e){
  x += 1;
  repaint();
 }
 
 @Override
 public void paint(Graphics g){
  g.setColor(new Color(111,222,111));
  g.fillRect(0, 0, getWidth(), getHeight());
  g.setColor(Color.RED);
  g.drawRoundRect(x, 200, 40, 40, 10, 10); 
 }
}