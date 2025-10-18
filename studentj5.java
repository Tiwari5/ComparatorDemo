import java.util.Scanner;

class leapYear {
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int num;
System.out.println("Enter the number");
num=sc.nextInt();
if(num==1)
{
System.out.println("Monday");
}
else if(num==2)
{
System.out.println("Tuesday");
}
else if(num==3)
{
System.out.println("Wednesday");
}
else if(num==4)
{
System.out.println("Thursday");
}
else if(num==5)
{
System.out.println("Friday");
}
else if(num==6)
{
System.out.println("Saturday");
}
else if(num==7)
{
    System.out.println("Sunday");
}
else
{
    System.out.println("Not a day");
}
}
}