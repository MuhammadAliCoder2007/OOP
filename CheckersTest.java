import java.awt.Color;
import java.awt.event.*;
import java.awt.Graphics;
import javax.swing.JFrame;

public class CheckersTest extends JFrame implements MouseListener{

    public CheckersBoard board = new CheckersBoard();
    private int stX=0, stY=0;
    

    public CheckersTest() {
        super("Left to select, Right to move");
        addMouseListener(this);
        this.setSize(500, 530);
        this.setDefaultCloseOperation(3);
        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
     int x = e.getX()/50-1;
     int y = (e.getY()-30)/50-1;
     int btn = e.getButton(); 
        System.out.printf("Mouse Clicked at: (%d, %d, %d) : %d \n",x,y,btn,board.get(x,y));
        if(btn==1){
         stX = x;
         stY = y;
        }
        if(btn==3){
         board.move(stX,stY,x,y);
            System.out.printf("Move: (%d, %d) -> (%d, %d)\n",stX, stY, x,y);
         repaint();
        }
 }

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e){} 

    public void paint(Graphics g) {
        Color[] boxCol = new Color[]{Color.lightGray, new Color(113, 56, 0)};
        Color[] pieceCol = new Color[]{Color.black, Color.red};
        g.setColor(new Color(214, 145, 75));
        g.fillRect(0, 0, 500, 530);

        for(int x = 50; x <= 400; x += 50) {
            for(int y = 50; y <= 400; y += 50) {
                int gx = x / 50 - 1;
                int gy = y / 50 - 1;
                int boxNum = (gx + gy) % 2;
                g.setColor(boxCol[boxNum]);
                g.fillRect(x, y + 30, 50, 50);
                int pieceNum = this.board.get(gx, gy);
                if (pieceNum > 0) {
                    g.setColor(pieceCol[pieceNum - 1]);
                    g.fillOval(x + 5, y + 35, 40, 40);
                }
            }
        }

    }

 public static void delay(long len) {
        try {
            Thread.sleep(len);
        } catch (InterruptedException var3) {
            System.out.println(var3);
        }

    }

    public static void main(String[] args) {
        CheckersTest frame = new CheckersTest();

    }
}


