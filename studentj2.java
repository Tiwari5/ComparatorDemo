import java.util.Scanner;

class youngNot{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the age");
int age=sc.nextInt();
if (age>=15 && age<=55)
{
System.out.println("This is young");
}
else
{
System.out.println("This is not young");
}
}
}