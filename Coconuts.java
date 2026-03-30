import java.util.Scanner;

public class Coconuts
{
public static void main(String[] args) throws Exception
{
Scanner kb = new Scanner(System.in);

System.out.println("Enter an integer (a):");
int a = kb.nextInt();

int initialCoconuts = 12495 + 15625 * a;
System.out.println("Initial number of coconuts: " + initialCoconuts);

int remainingCoconuts = initialCoconuts;

int sailor1 = remainingCoconuts / 5;
System.out.println(sailor1 + " Coconuts Monkey : 1" );
remainingCoconuts = remainingCoconuts - sailor1;
--remainingCoconuts;

int sailor2 = (remainingCoconuts / 5);
System.out.println(sailor2 + " Coconuts Monkey : 1");
remainingCoconuts = remainingCoconuts - sailor2;
--remainingCoconuts;

int sailor3 = (remainingCoconuts / 5);
System.out.println(sailor3 + " Coconuts Monkey : 1");
remainingCoconuts = remainingCoconuts - sailor3;
--remainingCoconuts;

int sailor4 = (remainingCoconuts / 5);
System.out.println(sailor4 + " Coconuts Monkey : 1");
remainingCoconuts = remainingCoconuts - sailor4;
--remainingCoconuts;

int sailor5 = (remainingCoconuts / 5);
System.out.println(sailor5 + " Coconuts Monkey : 1");
remainingCoconuts = remainingCoconuts - sailor5;
--remainingCoconuts;


System.out.println("In the morning " + remainingCoconuts +" coconuts remain, each sailor gets "+ remainingCoconuts / 5 + " and 1 for the monkey");

}
}