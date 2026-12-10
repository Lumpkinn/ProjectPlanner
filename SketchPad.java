import java.awt.*; import java.awt.event.*;
import java.io.*; import javax.swing.*;
import javax.swing.border.BevelBorder;

public class SketchPad extends JPanel
{
     private Sketch userDraw = new Sketch();
     protected ColorPicker UserColor = new ColorPicker();
     //Constructor
     public SketchPad()
     {
          setSize(50,50);
          setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
          //Smaller Panel for tools.
          //JPanel Tools = new JPanel();
          //Tools.add(UserColor);
          //add(Tools);
          JLabel draw = new JLabel("Draw");
          add(draw);
          add(userDraw);
     }
}

class Sketch extends JPanel implements MouseListener
{
    //This variable will be constant for now, but i'll keep it public on the off chance that I add a slider for the size of the brush.
    protected int brushlength = 10;
    private int xpos, ypos;
    protected boolean isdraw;
    //Class for creating the drawing window
    public Sketch()
    {
         //Basic design stuff
         setSize(50,50);
         setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
         setBorder(BorderFactory.createLineBorder(Color.black));
          
    }
    //MouseListener to get the new xpos and ypos.
    public void mouseDragged(MouseEvent me)
    {
         //Setting the new X and Y Positions
         xpos = me.getX();
         ypos = me.getY();
         repaint();
    }
    //Updating x and y pos so you can just draw dots.
    @Override
    public void mouseClicked(MouseEvent me) 
    {
          xpos = me.getX();
          ypos = me.getY();
          repaint();
          throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mousePressed(MouseEvent me) 
    {
          xpos = me.getX();
          ypos = me.getY();
          repaint();
          throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseReleased(MouseEvent me) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseEntered(MouseEvent me) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mouseExited(MouseEvent me) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    //Handling the drawing itself.
    @Override
    protected void paintComponent(Graphics g)
    {
     super.paintComponent(g);
     //Get color from colorchooser and set it. For now, default is black
     g.setColor(Color.black);
     //Dividing by 2 to center it, as opposed to having it in the top right corner.
     g.fillOval(xpos-brushlength/2, ypos-brushlength/2, brushlength, brushlength);
    }
}