import java.util.Scanner;

public class CounterExample
{
public static void main(String[]args)
{
Scanner kb = new Scanner(System.in);
Counter kg = new Counter();

System.out.println("Enter numbers and press Zero to stop");

while(true)
{
int num = kb.nextInt();
if(num == 0)
{
break;
}
kg.add();
}

System.out.println("Number of ints are " + kg.getValue());
}
}