import java.awt.*;
 import java.awt.event.*;
import javax.swing.*;

public class SketchPad extends JPanel
{
     protected Color BRUSH_COLOR;
     private final Sketch userDraw = new Sketch();
     //Constructor
     public SketchPad()
     {
          setSize(50,50);
          setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
          //Smaller Panel for tools.
          JPanel Tools = new JPanel();
          JButton color = new JButton("Color");
          color.addActionListener((ActionEvent e) -> {ColorPicker PickColor = new ColorPicker();}); //Don't forget to set BRUSH_COLOR to the value from the colorchooser
          JSlider brushsize = new JSlider(1, 15);
          Tools.add(brushsize);
          Tools.add(color);
          add(Tools);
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
    
    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBorder(BorderFactory.createLineBorder(Color.black));
    Dimension size = new Dimension(200,200);
    setMaximumSize(size);
    System.out.println(size.getWidth());
    JLabel word = new JLabel("test");
    add(word);
    setSize(50,50);
    addMouseMotionListener(new MouseAdapter()
    {
    //MouseListener to get the new xpos and ypos.
    @Override
    public void mouseDragged(MouseEvent me)
    {
         //Setting the new X and Y Positions
         xpos = me.getX();
         ypos = me.getY();
         System.out.print("yo");
         repaint();
    }
    });
    setVisible(true);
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

    @Override
    public void mouseClicked(MouseEvent me) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void mousePressed(MouseEvent me) {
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
}