import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import java.io.FileReader;

public class courses
{
public static void main(String[] args)
{
Scanner inputStream = null;

double totalPoints = 0;
int courseCount = 0;

try
{
inputStream = new Scanner(new FileReader("courses.txt"));

while(inputStream.hasNext())
{
String course = inputStream.next();
String grade = inputStream.next();


int gradePoint = 0;

if(grade.equals("A")) gradePoint = 4;
else if(grade.equals("B")) gradePoint = 3;
else if(grade.equals("C")) gradePoint = 2;
else if(grade.equals("D")) gradePoint = 1;
else if(grade.equals("F")) gradePoint = 0;

totalPoints += gradePoint;
courseCount++;
}

double gpa = 0;
if(courseCount > 0)
{
gpa = Math.round((totalPoints / courseCount) * 100) / 100.0;
}

System.out.println("GPA:" + gpa);

}
catch(FileNotFoundException e)
{
System.out.println("File not found, program to end.");
System.exit(0);
}

1
inputStream.close();
}
}
