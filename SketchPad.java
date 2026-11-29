import java.awt.*; import java.awt.event.*;
import java.io.*; import javax.swing.*;

public class SketchPad extends JPanel
{
     //Panel for the drawing, color picker 
     //?Maybe add in some other tools?
     //TODO: Make the basic drawing application, and keep it inside of the JPanel
     public SketchPad()
     {
          setOpaque(false);
          addMouseMotionListener(new MouseMotionAdapter()
                    {
               @Override 
               public void mouseMoved(MouseEvent e)
               {
                    repaint();
               }
          });
     }
     //Handles the pencil
     //TODO: Add in a eraser too!
     @Override 
     protected void paintComponent(Graphics g)
     {
          //Brush size
          //?If i have time, do I wanna let the user change the brush size with a slider?
          @SuppressWarnings("unused")
          int radius = 10;
          super.paintComponent(g);
          int xpos = MouseInfo.getPointerInfo().getLocation().x - getLocationOnScreen().x;
          int ypos = MouseInfo.getPointerInfo().getLocation().x - getLocationOnScreen().x;
          g.setColor(Color.black);
     }
     
     
}

//This class makes a custom JPanel that will let the user sketch some stuff!

class JSketchPane
{    
     //Constructor
     public JSketchPane()
     {}

     private createPanel()
     {
          //Setting up everything for the panel
          JPanel Sketch = new JPanel();
          Sketch.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
          Sketch.addMouseListener(new MouseAdapter()
          {
               public void mousePressed(MouseEvent m)
               {
                    //Code for detecting when the mouse is pressed goes here
                    //*Check for left and right click, one for drawing, one for erasing. */
               }
               public void mouseReleased(MouseEvent m)
               {
                    //Stop drawing
               }
          });
          Sketch.addMouseMotionListener(new MouseMotionAdapter() {
               public void mouseDragged(MouseEvent m)
               {
                    //For dragging the mouse.
               }
               
          });
          // ??? Fix this later
          this.setContentPane(Sketch);
          this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          

     }
}