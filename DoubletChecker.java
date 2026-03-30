import java.util.Scanner;
import java.io.File;

public class DoubletChecker 
{
public static void main(String[] args) 
{
try 
{
Scanner inputStream = new Scanner(new File("doublet.txt"));

while (inputStream.hasNext()) 
{
String word1 = inputStream.next();
String word2 = inputStream.next();

System.out.print(word1 + " " + word2 + " is ");

int diffCount = 0;

if (word1.length() == word2.length()) 
{
for (int i = 0; i < word1.length(); i++) 
{
if (word1.charAt(i) != word2.charAt(i)) 
{
diffCount++;
}
}

if (diffCount == 1) 
{
System.out.println("doublet");
} else {
System.out.println("not doublet");
}
} 

}

inputStream.close();
} catch (Exception e) 
{
System.out.println("File not found, program to end.");
}
}
}
