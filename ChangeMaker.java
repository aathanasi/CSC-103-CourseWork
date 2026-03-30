import java.util.Scanner; 

public class ChangeMaker
{
public static void main(String[] args) throws Exception
{
Scanner sc = new Scanner(System.in);

System.out.println("Enter an amount of change in cents: ");
int amount = sc.nextInt();

int fiftycents = amount / 50;
amount %=50;

int quarters = amount / 25;
amount %=25;

int dime = amount / 10;
amount %=10;

int nickel = amount / 5;
amount %=5;

int pennies = amount;
amount %=1;

int totalAmount = fiftycents + quarters + dime + nickel + pennies;

System.out.println("Fifty-Cent Pieces: " + fiftycents);
System.out.println("Quarters: " + quarters);
System.out.println("Dime: " + dime);
System.out.println("Nickel: " + nickel);
System.out.println("Pennies: " + pennies);
System.out.println("Total Number of Coins: " + totalAmount);




}
}