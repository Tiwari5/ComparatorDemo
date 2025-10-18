import java.util.Scanner;

class gradeMark{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the marks");
int x=sc.nextInt();
int y=sc.nextInt();
int z=sc.nextInt();
float ave= (float)(x+y+z)/2;
if(ave>=80)
{
System.out.println("Grade A");
}
else if(ave>=70 && ave<80)
{
System.out.println("Grade B");
}
else if(ave>=60 && ave<70)
{
System.out.println("Grade C");
}
else if(ave>=50 && ave<60)
{
System.out.println("Grade D");
}
else if(ave>=40)
{
System.out.println("Grade E");
}
}
}