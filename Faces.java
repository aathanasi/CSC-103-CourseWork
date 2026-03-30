import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Faces extends JFrame
{
public Faces()
{
super("Favorite Characters");

setSize(400, 400);
setLocation(100, 100);
setLayout(new BorderLayout());

JPanel buttonPanel = new JPanel();
JButton btn1 = new JButton("Bart");
JButton btn2 = new JButton("Homer");
JButton btn3 = new JButton("Marge");
buttonPanel.add(btn1);
buttonPanel.add(btn2);
buttonPanel.add(btn3);
add(buttonPanel, BorderLayout.NORTH);

String[] imageFiles = {"bart.png", "homer.png", "marge.png"};
String[] quotes = {"Eat my shorts!","Oh!","Don't have a cow, man!"};

int index = new Random().nextInt(3);
ImageIcon img = new ImageIcon(imageFiles[index]);
JLabel imageLabel = new JLabel(img, SwingConstants.CENTER);
add(imageLabel, BorderLayout.CENTER);

JLabel quoteLabel = new JLabel(quotes[index], SwingConstants.CENTER);
add(quoteLabel, BorderLayout.SOUTH);
setVisible(true);
}

public static void main(String[] args)
{
new Faces();
}
}
