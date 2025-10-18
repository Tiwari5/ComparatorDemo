public class ReverseTriangleStar {
    public static void main(String[] args){
        for(int i=1; i<=8;i++){

            for(int space=1; space<i; space++){
                System.out.print(" ");
            }

            for(int star=i; star<=9; star++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
}
