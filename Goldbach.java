import java.util.Scanner;
public class Goldbach
{
public static void main(String[]args)
{
Scanner kb = new Scanner(System.in);
int choice = 1;

while (choice == 1){
System.out.println("Enter an even positive integer greater than 2:");
int n = kb.nextInt();

if(n > 2 && n % 2 == 0){
goldBach (n);
} else {
System.out.println("Enter an even positive integer greater than 2:");
}

System.out.println("Play Again? Enter 1 for Yes");
choice = kb.nextInt();
}
}

public static void goldBach (int n) {
for (int i = 2; i <= n / 2; i++) {
if (Prime(i) && Prime(n - i)){
System.out.println(n + " = " + i + " + " + (n - i));
return;
}
}
}

public static boolean Prime (int n) {
if (n <= 1) return false; 
for (int i = 2; i <= Math.sqrt(n); i++) {
if (n % i == 0) {
return false;
}
}
return true;
}


}
