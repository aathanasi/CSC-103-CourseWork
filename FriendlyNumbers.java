import java.util.Scanner;

public class FriendlyNumbers
{
public static void main(String[] arg) throws Exception
{
Scanner kb = new Scanner(System.in);

System.out.println("Please enter a five digit integer");

int number = kb.nextInt();

int digit1 = number / 10000;
int digit2 = number / 1000;
int digit3 = number / 100;
int digit4 = number / 10;
int digit5 = number;

boolean Friendly = true;

if (digit1 % 1 != 0){
Friendly = false;
}

if (digit2 % 2 != 0){
Friendly = false;
}

if (digit3 % 3 != 0){
Friendly = false;
}

if (digit4 % 4 != 0){
Friendly = false;
}

if (digit5 % 5 != 0){
Friendly = false;
}

if (Friendly) {
System.out.println("The number is Friendly. Well done.");
} else {
System.out.println("Sorry that is incorrect. Please try again.");
}

}
}