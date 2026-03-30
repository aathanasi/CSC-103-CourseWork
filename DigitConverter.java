import java.util.Scanner;

public class DigitConverter
{
public static void main(String[] arg) throws Exception
{
Scanner kb = new Scanner(System.in);

System.out.print("Enter a number: ");
int userInput = kb.nextInt();

if (userInput == 0){
System.out.println("You typed in the digit Zero!");
}else if (userInput == 1){
System.out.println("You typed in the digit One!");
}else if (userInput == 2){
System.out.println("You typed in the digit Two!");
}else if (userInput == 3){
System.out.println("You typed in the digit Three!");
}else if (userInput == 4){
System.out.println("You typed in the digit Four!");
}else if (userInput == 5){
System.out.println("You typed in the digit Five!");
}else if (userInput == 6){
System.out.println("You typed in the digit Six!");
}else if (userInput == 7){
System.out.println("You typed in the digit Seven!");
}else if (userInput == 8){
System.out.println("You typed in the digit Eight!");
}else if (userInput == 9){
System.out.println("You typed in the digit Nine!");
}
System.out.println("Bye!");
}
}