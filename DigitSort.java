import java.util.Arrays;

public class DigitSort 
{
public static void main(String[] args) 
{
int[] array = {1234, 3, 9876, 3321, 6719};
int size = array.length;
sortByDigit(array, size);
displayArray(array, size);
}

public static void sortByDigit(int[] array, int size) 
{

for (int digitPosition = 3; digitPosition >= 0; digitPosition--) 
{
int[] tempArray = new int[size];
int[] count = new int[10];

for (int i = 0; i < size; i++)
{
int digit = getDigit(array[i], digitPosition);
count[digit]++;
}

for (int i = 1; i < 10; i++)
{
count[i] += count[i - 1];
}


for (int i = size - 1; i >= 0; i--)
{
int digit = getDigit(array[i], digitPosition);
tempArray[count[digit] - 1] = array[i];
count[digit]--;
}

System.arraycopy(tempArray, 0, array, 0, size);

System.out.print((4 - digitPosition) + " PASS: ");
displayArray(array, size); 
}
}

private static int getDigit(int number, int position)
{
return (number / (int) Math.pow(10, position)) % 10;
}

private static void displayArray(int[] array, int size)
{
for (int i = 0; i < size; i++)
{
System.out.print(String.format("%d ", array[i])); 
}
System.out.println();
}
}
