import java.util.Scanner;

public class Baseball
{
public static void main(String[] arg) throws Exception
{
Scanner kb = new Scanner(System.in);

System.out.println("Please enter an integer");
double n = kb.nextInt();

for (int i = 1; i <= n; i++) 
{
n *= (2.0 * i - 1) / (2.0 * i);
}


System.out.println("The probability that the series will go all the way is: " + n);

}
}