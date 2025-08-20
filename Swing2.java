import javax.swing.*;

import java.awt.event.*;
// You implement interfaces
// An interface is an agreement between us and Java
//Out interface is a list of methods that we agree to add to our programs
// Java agrees to call these methods at the right time

class Swing2 extends JFrame implements ActionListener{ 
 JButton load = new JButton("Load");
 JButton save = new JButton("Save");
 JButton exit = new JButton("Exit");
  public Swing2() {
    super("Swing Example");
    setSize(100,200);
    
    JPanel pane = new JPanel();
    load.addActionListener(this);
    save.addActionListener(this);
    exit.addActionListener(this);
    pane.add(load);
    pane.add(save);
    pane.add(exit);
    
    add(pane);
    
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
  }
  public void actionPerformed(ActionEvent e) {
   Object src = e.getSource();  // reference to the button that was pressed
   if(src ==load) {
     setTitle(":Loading.." );
   }
   System.out.println(e.getActionCommand()); 
  }
  
  public static void main(String[]args) {
    Swing2  eg1 = new Swing2(); 
    eg1.setTitle("Hello");
  }
}