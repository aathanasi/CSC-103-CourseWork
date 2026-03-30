import java.util.Scanner;

public class DemoAddingBigInts
{
public static void main(String[] args)
{
Scanner input = new Scanner(System.in);
System.out.print("Enter first big number: ");
String num1 = input.nextLine();
System.out.print("Enter second big number: ");
String num2 = input.nextLine();

AddingBigInts adder = new AddingBigInts();
String result = adder.add(num1, num2);

System.out.println("Sum: " + result);
}
}
