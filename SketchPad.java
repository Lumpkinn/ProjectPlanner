import java.awt.*; import java.awt.event.*;
import java.io.*; import javax.swing.*;
import javax.swing.border.BevelBorder;

public class SketchPad extends JPanel
{
     Boolean isDraw = false;
     int xpos, ypos, oldx, oldy;
     // ??? Fix this later
     //this.setContentPane(Sketch);
     //this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     //Panel for the drawing, color picker 
     //?Maybe add in some other tools?
     //TODO: Make the basic drawing application, and keep it inside of the JPanel
     public SketchPad()
     {    
          createPanel();
          //Basic setup for the widget
          setBorder(BorderFactory.createLineBorder(Color.black));
     }
     private void createPanel()
     {
          //Setting up everything for the panel
          JPanel Sketch = new JPanel();
          Sketch.setSize(25,25);
          Sketch.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
          Sketch.addMouseMotionListener(new MouseMotionAdapter() {
               public void mouseDragged(MouseEvent m)
               {
                    //For dragging the mouse.
                    if (SwingUtilities.isLeftMouseButton(m) == true) {isDraw = true;}
                    xpos = m.getX();
                    ypos = m.getY();
                    oldx = xpos;
                    oldy = ypos;
               }
               
          });
     }
     //Handles the pencil
     //TODO: Add in a eraser too!
     @Override 
     public void paintComponent(Graphics g)
     {
          //Brush size
          //?If i have time, do I wanna let the user change the brush size with a slider?
          int radius = 10;
          super.paintComponent(g);
          g.setColor(Color.black);
          g.fillRect(xpos, ypos, radius, radius );
     }
     
     
}

