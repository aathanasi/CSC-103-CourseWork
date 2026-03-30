import javax.swing.*;
import java.awt.*;

public class IDCard extends JFrame
{
public IDCard()
{
super("ID Card");
setBounds(0, 0, 250, 150);
setResizable(false);
setBackground(Color.BLUE);
setLayout(new BorderLayout());

JLabel name = new JLabel("Peter Pan", SwingConstants.CENTER);
JLabel jobTitle = new JLabel("Java Programmer", SwingConstants.CENTER);
JLabel peter = new JLabel(new ImageIcon("peter.jpg")); // make sure file exists

JPanel westPanel = new JPanel(new GridLayout(3, 1));
westPanel.add(new JLabel("Height: 6'2\"", SwingConstants.CENTER));
westPanel.add(new JLabel("Weight: 196", SwingConstants.LEFT));
westPanel.add(new JLabel("Eyes: Brown", SwingConstants.LEFT));

JPanel eastPanel = new JPanel(new GridLayout(3, 1));
eastPanel.add(new JLabel("187 East St.", SwingConstants.LEFT));
eastPanel.add(new JLabel("New York City", SwingConstants.LEFT));
eastPanel.add(new JLabel("New York", SwingConstants.LEFT));

add(name, BorderLayout.NORTH);
add(jobTitle, BorderLayout.SOUTH);
add(westPanel, BorderLayout.WEST);
add(eastPanel, BorderLayout.EAST);
add(peter, BorderLayout.CENTER);

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setVisible(true);
}

public static void main(String[] args)
{
new IDCard();
}
}
