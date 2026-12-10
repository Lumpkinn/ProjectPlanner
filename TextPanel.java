import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.filechooser.*;

//Todo: handle text wrapping when you load a file
public class TextPanel extends JPanel
{  
    private final static JTextArea Notes = new JTextArea("Add text here!", 5,5);
    public TextPanel()
    {
        //Basic setup, like the text input field, and the label for the widget
        JLabel Header = new JLabel("Notepad");
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        setBorder(BorderFactory.createLineBorder(Color.black));
        
        //Text input management
        
        Notes.setEditable(true);
        JScrollPane NotePad = new JScrollPane(Notes); 
        
        //JButtons for loading text, and setting color
        JButton Color = new JButton("Pick text color");
        JButton Load = new JButton("Load Text");
        JButton Save = new JButton("Save to file");
        //For holding the text elements, and the buttons
        JPanel UIContainer = new JPanel(new FlowLayout());
        
        //Adding elements to panel
        UIContainer.add(Color);
        UIContainer.add(Header);
        UIContainer.add(Load);
        UIContainer.add(Save);
        //Adding all of the basic elements to the widget.
        add(UIContainer);
        add(NotePad);        
        Notes.setEditable(true);
          
        //For loading text from files
        Load.addActionListener((ActionEvent e) -> 
        {
            JFileChooser Filepick = new JFileChooser();
            FileNameExtensionFilter textfile = new FileNameExtensionFilter("Text Files","txt");
            Filepick.addChoosableFileFilter(textfile);
            Filepick.showOpenDialog(null);
            File file = Filepick.getSelectedFile();
            Filepick.setFileFilter(textfile);
            try (Scanner reader = new Scanner(file))
            {
                String data = "";
                while (reader.hasNextLine())
                {
                    data = data + " " + reader.nextLine();
                    System.out.print(data);
                }
                Notes.setText(data);
            }
             
            catch(Exception exception)
            { 
                System.out.println("An Error has occurred.");
                System.out.println("There is an issue with loading the file."); 
            }
          });
        
        //For custom text color, adds a custom window holding the Colorpicker to set the text color (You should probably have a button to confirm the color. )
        Color.addActionListener((ActionEvent e) -> 
        {
            //! Add in the ColorPicker!!!!
            //*This code block makes a new window, and show the colorpanel inside of it to let the user pick whatever they want...
            ColorPicker textColor = new ColorPicker();
            Notes.setForeground(textColor.color_of_text);
            
            
        });

        //!Fix path issues with the program!!!
        Save.addActionListener((var e) ->
        {
            //*Make new folder, and check if its already been made. once it exists, then add the files to the folder, and make sure that filepicker starts in that folder after its been created*/
            //!Get the relative path of the program! folder will need to be made in the same directory!
            File data = new File("Planning Data");
            if (data.mkdir())
                {
                    try{
                    String fileName = JOptionPane.showInputDialog("What should the file name be?");
                    //!Make sure to check if the file already exists! 
                    //!Make sure to get the path!
                    File userFile = new File(fileName);
                    FileWriter scribe = new FileWriter(userFile, true);
                    scribe.write(Notes.getText()); 
                    
                    scribe.close();
                    }
                    catch (Exception except)
                    {
                        JOptionPane.showConfirmDialog(null, "An error has occurred, Exiting program.", "Error", JOptionPane.INFORMATION_MESSAGE);
                        System.exit(0);
                    }
                }
            else
                {
                    System.err.println("The File already exists.");
                    try{
                    String fileName = JOptionPane.showInputDialog("What should the file name be?");
                    //!Make sure to check if the file already exists! 
                    //!Make sure to get the path!
                    File userFile = new File(fileName);
                    FileWriter scribe = new FileWriter(userFile, true);
                    scribe.write(Notes.getText()); 
                    
                    scribe.close();
                    }
                    catch (Exception except)
                    {
                        JOptionPane.showConfirmDialog(null, "An error has occurred, Exiting program.", "Error", JOptionPane.INFORMATION_MESSAGE);
                          System.exit(0);
                    }
                }
        });
    }
}

