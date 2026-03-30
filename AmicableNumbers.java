import java.util.Scanner;

public class AmicableNumbers {

public static int sumOfProperDivisors(int num) {
int sum = 0;
for (int i = 1; i <= num / 2; i++) {
if (num % i == 0) {
sum += i;
}

}
return sum;
}

public static void main(String[] args) {
Scanner kb = new Scanner(System.in);
int choice;

do {
System.out.print("Enter the first number: ");
int num1 = kb.nextInt();
System.out.print("Enter the second number: ");
int num2 = kb.nextInt();

int sum1 = sumOfProperDivisors(num1);
int sum2 = sumOfProperDivisors(num2);

if (sum1 == num2 && sum2 == num1) {
System.out.println(num1 + " and " + num2 + " are amicable numbers.");
} else {
System.out.println(num1 + " and " + num2 + " are not amicable numbers.");
}

System.out.print("Run again? Type 1 for Yes and any other digit for No :" );
choice = kb.nextInt();

} while (choice == 1);

}
}