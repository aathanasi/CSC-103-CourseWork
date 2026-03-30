import java.util.Scanner; 
public class Evens
{
public static int evens(int n)
{
if(n < 0) return 0;
if(n % 2 != 0) n--;

if(n == 0)
{
System.out.print("0");
return 1;
} else {
System.out.print(n + ",");
return 1 + evens(n - 2);
}
}

public static void main (String[] args)
{
Scanner input = new Scanner(System.in);
System.out.print("Enter a positive integer or 0 to end: ");
int n = input.nextInt();
while (n != 0)
{
System.out.print("The number of even integers between 0 and " + n + " is: ");
System.out.println(evens(n));
System.out.print("Enter a positive integer or 0 to end: ");
n = input.nextInt();
}
System.out.println("Bye");
}


}