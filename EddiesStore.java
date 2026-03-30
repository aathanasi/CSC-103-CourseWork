import java.util.*;
import java.io.*;

public class EddiesStore
{
static ArrayList<Item> inventory = new ArrayList<>();

public static void main(String[] args) throws Exception
{
loadItems();
Scanner kb = new Scanner(System.in);
String choice;

do
{
printMenu();
choice = kb.nextLine().toLowerCase();

switch (choice)
{
case "a":
checkOut(kb);
break;

case "b":
checkIn(kb);
break;

case "c":
search(kb);
break;

case "e":
displaySorted();
break;

case "f":
addItem(kb);
break;

}

} while (!choice.equals("h"));
}

public static void loadItems() throws Exception
{
Scanner file = new Scanner(new File("data.txt"));
while (file.hasNext()) 
{
String type = file.next();
if (type.equals("G"))
{
String title = file.next();
double fee = file.nextDouble();
int status = file.nextInt();
int age = file.nextInt();
String renter = file.next();
inventory.add(new Game(title, fee, status, age, renter));
} 
else if (type.equals("M"))
{
String title = file.next();
int time = file.nextInt();
double fee = file.nextDouble();
String rating = file.next();
char format = file.next().charAt(0);
int status = file.nextInt();
String renter = file.next();
inventory.add(new Movie(title, time, fee, rating, format, status, renter));
}
}
file.close();
}

public static void printMenu()
{
System.out.println("""
a. Check out an item
b. Check in an item
c. Search for an item by title
e. Display inventory sorted by title
f. Add a new item
g. Display menu
h. Exit
""");
}

public static void checkOut(Scanner kb)
{
System.out.print("Enter item title: ");
String title = kb.nextLine();
for (Item item : inventory) {
if (item.getTitle().equalsIgnoreCase(title)) {
if (item.getStatus() == 0) {
System.out.println("Already checked out.");
return;
}
System.out.print("Enter renter name (Last,First): ");
item.setRenter(kb.nextLine());
item.setStatus(0);
System.out.println("Item checked out.");
return;
}
}
System.out.println("Item not found.");
}
   
public static void checkIn(Scanner kb)
{
System.out.print("Enter item title: ");
String title = kb.nextLine();
for (Item item : inventory) {
if (item.getTitle().equalsIgnoreCase(title))
{
if (item.getStatus() == 1)
{
System.out.println("Already checked in.");
return;
}
item.setStatus(1);
item.setRenter("none");
System.out.println("Item checked in.");
return;
}
}
System.out.println("Item not found.");
}
   
public static void search(Scanner kb)
{
System.out.print("Enter item title to search: ");
String title = kb.nextLine();
for (Item item : inventory)
{
if (item.getTitle().equalsIgnoreCase(title)) 
{
System.out.println(item);
return;
}
}
System.out.println("Item not found.");
}
   
public static void displaySorted()
{
Collections.sort(inventory);
for (Item item : inventory)
{
System.out.println(item);
}
}
   
public static void addItem(Scanner kb)
{
System.out.print("Enter type (G/M): ");
String type = kb.nextLine();
if (type.equalsIgnoreCase("G")) 
{
System.out.print("Enter title: ");
String title = kb.nextLine();
System.out.print("Enter fee: ");
double fee = Double.parseDouble(kb.nextLine());
System.out.print("Enter status (1 for in stock): ");
int status = Integer.parseInt(kb.nextLine());
System.out.print("Enter age level: ");
int age = Integer.parseInt(kb.nextLine());
System.out.print("Enter renter: ");
String renter = kb.nextLine();
inventory.add(new Game(title, fee, status, age, renter));
}
else if (type.equalsIgnoreCase("M"))
{
System.out.print("Enter title: ");
String title = kb.nextLine();
System.out.print("Enter time: ");
int time = Integer.parseInt(kb.nextLine());
System.out.print("Enter fee: ");
double fee = Double.parseDouble(kb.nextLine());
System.out.print("Enter rating: ");
String rating = kb.nextLine();
System.out.print("Enter format (B/D): ");
char format = kb.nextLine().charAt(0);
System.out.print("Enter status: ");
int status = Integer.parseInt(kb.nextLine());
System.out.print("Enter renter: ");
String renter = kb.nextLine();
inventory.add(new Movie(title, time, fee, rating, format, status, renter));
}
}
}
