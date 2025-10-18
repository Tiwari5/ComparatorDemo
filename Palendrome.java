public class Palendrome {
    public static void main(String[] args){
     palendromeNumber(1221);
    }
    

    public static void palendromeNumber(int num){
        int res = 0;
        int count=num;
        while(num>0) {
          int digit = num%10;
           res = res*10 +  digit;
        num = num/10;
         
        }
        System.out.print("Palendrome Number : " +(res==count));     
    }

    }



