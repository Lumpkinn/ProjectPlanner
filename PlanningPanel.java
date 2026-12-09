import java.awt.*;
import javax.swing.*;
import javax.sound.*; import javax.sound.sampled.*;
//?maybe add a custom icon?? 
//!Resize when new item is added to the checklist to avoid stuff getting cut off! 
//This class makes the background

public class PlanningPanel extends JPanel
{       
     //TODO: Organize everything properly, add in the background, and beautify the gui!
     final static private Dimension WindowSize = Toolkit.getDefaultToolkit().getScreenSize();
     public PlanningPanel() 
     {
          //Basic setup for the window, like the size, background, layout manager, and it's title.
          setLayout(new BorderLayout(20,20));
          setSize(350, WindowSize.width);
          //adding each of the custom panels.
          Checklist todolist = new Checklist();
          TextPanel notes = new TextPanel();
          SketchPad draw = new SketchPad();
          add(notes, BorderLayout.NORTH);
          add(todolist);    
          add(draw,BorderLayout.SOUTH);
     }
     
     private final Image bg = Toolkit.getDefaultToolkit().createImage("assets/Background.gif");
     @Override
     protected void paintComponent(Graphics g)
     {
          super.paintComponent(g);
          //*Hypothetically, Adding an imageobserver in place of the null value SHOULD make the background animated. Test that out later.          
          g.drawImage(bg,0,0,null,this);
     }
     
     public static void main(String[] args) 
     {    
          //Creating frame and adding in the planning panel
          JFrame mainwindow = new JFrame();
          Container mainframe = mainwindow.getContentPane();
          mainframe.setLayout(new FlowLayout());
          PlanningPanel test = new PlanningPanel();
          mainwindow.add(test); 
          mainwindow.setSize(500, WindowSize.width);
          mainwindow.pack();
          //Basic frame management
          mainwindow.setResizable(false);
          mainwindow.setVisible(true);
          mainwindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          
          //System.out.println(System.getProperty("java.class.path"));    
     }
}