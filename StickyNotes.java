import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;




public class StickyNotes extends JPanel
{
     //This class is supposed to make a new panel, and prompt the user for which widget the user wants 
     protected ArrayList<String> Notes = new ArrayList<String>();
     private final Image bg = Toolkit.getDefaultToolkit().createImage("assets/StickyBG.gif");
     private JLabel StickyHeader = new JLabel("Make a new note.");
     private JButton NewNote = new JButton("New Note.");
     
     public StickyNotes()
     {
          NewNote.addActionListener((ActionEvent e )->
          {
               String[] Widgets = {"Text Panel", "Checklist", "Sketchpad"};
               String input = (String) JOptionPane.showInputDialog(this, "What Widget do you want to add?", "New StickyNote", JOptionPane.QUESTION_MESSAGE, null, Widgets, "Text Panel");
               NewNote(input);
          });
          add(StickyHeader);
          add(NewNote);
     }
     //rewrite as a class, so you can add in the background.
     private void NewNote(String TypeOfNote)
     {
          //Creating the new JPanel for the window.
          
          
          
          //I KNOW THIS IS SUB-OPTIMAL!!! I wanted more practice with switch statements and enums in java though, so i decided to do it anyways :p
          enum Notetypes{NULL, CHECK_LIST, TEXTPANEL, SKETCHPAD}
          Notetypes currentVal = Notetypes.NULL;

          if(TypeOfNote.equals("Checklist") == true){currentVal = Notetypes.CHECK_LIST;}
          else if (TypeOfNote.equals("Text Panel") == true){currentVal = Notetypes.TEXTPANEL;}
          else if (TypeOfNote.equals("Sketchpad") == true) {currentVal = Notetypes.SKETCHPAD;}


          try {setContentPane(){@Override public void paintComponent(Graphics g){g.drawImage(bg, 0, 0, null);}}}
          //Don't forget to add it to a smaller JPanel!!!
          switch (currentVal)
          {
               case CHECK_LIST->
               {
                    Checklist StickyList = new Checklist(); 
                    JFrame Sticky = new JFrame("Sticky Note");
                    Sticky.add(StickyList); 
               }
               case TEXTPANEL -> {
                    TextPanel StickyText = new TextPanel(); 
                    JFrame Sticky = new JFrame("Sticky Note");
                    Sticky.add(StickyText);
               }
               case SKETCHPAD -> {
                    SketchPad StickySketch = new SketchPad();
                    JFrame Sticky = new JFrame("Sticky Note");
                    Sticky.add(StickySketch);
               }
               default -> {JOptionPane.showMessageDialog( "What you want to show up on the panel?");}//Add in a JOptionPane to tell them that nothings here.
          }
     }
}