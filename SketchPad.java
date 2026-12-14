import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
public class SketchPad extends JPanel
{
     protected static Color BRUSH_COLOR;
     private final Sketch userDraw = new Sketch();
     //Constructor

     public SketchPad()
     {
        setSize(50,50);
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        //Smaller Panel for tools.
        JPanel Tools = new JPanel();
        setBorder(BorderFactory.createLineBorder(Color.black));
        JButton color = new JButton("Pick a Color");
        color.addActionListener((ActionEvent e) -> {ColorPicker PickColor = new ColorPicker();}); //Don't forget to set BRUSH_COLOR to the value from the colorchooser
        JSlider brushsize = new JSlider(1, 15);
        Tools.add(brushsize);
        Tools.add(color);
        add(Tools);
        add(userDraw);
    }
}


class Sketch extends JPanel
{
    //This variable will be constant for now, but i'll keep it public on the off chance that I add a slider for the size of the brush.

    private ArrayList<Point> path;
    private ArrayList<ArrayList<Point>> points;
    protected boolean isdraw;
    //Class for creating the drawing window
    public Sketch()
    {
        //Basic design stuff
        points = new ArrayList<>(25);
        setLayout(new BoxLayout(this, BoxLayout.LINE_AXIS));
        setForeground(Color.white);
        setBorder(BorderFactory.createLineBorder(Color.black));
        Dimension size = new Dimension(350,200);
        setMaximumSize(size);
        setPreferredSize(size);
        //setSize(100,100);
        
        MouseAdapter mouse = new MouseAdapter()
        {
            @Override
            public void mousePressed(MouseEvent e)
            {
                path = new ArrayList<>(25);
                path.add(new Point(e.getX(), e.getY()));
                points.add(path);
            }

            @Override 
            public void mouseDragged(MouseEvent e)
            {
                Point point = new Point(e.getX(), e.getY());
                path.add(point);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e)
            {
                path = null;
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }
    @Override
    protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            for (ArrayList<Point> path : points)
            {
                Point from = null;
                for (Point p: path)
                    {
                        if (from != null)
                            {
                                g2.drawLine(from.x, from.y, p.x, p.y);
                            }
                        from = p;
                    }
            }
            g2.dispose();
        }
}



