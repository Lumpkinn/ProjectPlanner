import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;

public class ColorPicker implements ChangeListener
{
    protected Color color_of_text = (Color.blue);
    private static JColorChooser TextColor = new JColorChooser(Color.black);
    public ColorPicker()
    {
     //Handling JPanel, and adding colorpicker  
        JFrame ColorWindow = new JFrame("Pick a color");
        ColorWindow.setUndecorated(false);
        ColorWindow.setResizable(false);
        //Creating and adding the elements.
        JLabel Title = new JLabel("Pick your color!");
        ColorWindow.add(Title);
        ColorWindow.add(TextColor);
        ColorWindow.setLocation(300, 100);
        ColorWindow.pack();
        ColorWindow.setVisible(true);
        TextColor.getSelectionModel().addChangeListener(this);
    }     

    public void stateChanged(ChangeEvent e)
    {
          color_of_text = TextColor.getColor();
          System.out.println(color_of_text);       
    }
}