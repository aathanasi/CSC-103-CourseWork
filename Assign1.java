import java.util.Scanner;

public class Assign1
{
public static void main(String[] args)
{


Scanner sc = new Scanner(System.in);

System.out.println("Welcome to the Temperature Converter!");
System.out.println("Enter your temperature degrees Fahrenheit: ");

int fahrenheit = sc.nextInt();
int result = fahrenheit * 9/5 + 32;

System.out.println("Ok, that is " + result + ". Bye!");

System.out.println("Enter the distance to travel in nautical miles: ");
double nauticalmiles = sc.nextDouble();
double regularMiles = nauticalmiles * 1.1508;
System.out.println("The distance to travel in regular miles is:" + regularMiles + " miles");

System.out.println("Enter the top speed of the boat in knots: ");
double topSpeed = sc.nextDouble();
double travelatTop = topSpeed / 5.8;
System.out.println("The distance to travel in regular miles is:" + topSpeed + "  hours at " + travelatTop + " knots");


System.out.println("Enter the average speed of the boat in knots: ");
double averageSpeed = sc.nextDouble();
double travelTime = nauticalmiles / averageSpeed;
System.out.println("The average case travel time is:" + travelTime +  "hours at 4 knots ");



}

}