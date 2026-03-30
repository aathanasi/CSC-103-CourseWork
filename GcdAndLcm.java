import java.util.Scanner; 

public class GcdAndLcm
{
public static int gcd(int a, int b)
{
if (b == 0)
{
return a;
}
return gcd(b, a % b);
}

public static int lcm(int a, int b)
{
return (a * b) / gcd(a,b);
}

public static void main(String[]args)
{
Scanner input = new Scanner(System.in);
int choice; 

do
{

System.out.println("Please enter two integers");
int a = input.nextInt();
int b = input.nextInt();

int gcdResult = gcd(a , b);
int lcmResult = lcm(a , b);

System.out.println("The gcd of " + a + " and " + b + " is " + gcdResult);
System.out.println("The lcm of " + a + " and " + b + " is " + lcmResult);

System.out.println("Run Again? 1 for Yes, any other for No");
choice = input.nextInt();

} while (choice == 1);

System.out.println("Goodbye");

}
}