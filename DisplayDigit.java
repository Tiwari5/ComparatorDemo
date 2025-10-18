import java.util.*;
public class DisplayDigit {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int ref=0;
        while(n>0){
            ref=n%10;
            n=n/10;
        }
        System.out.println(ref);
    }
}
