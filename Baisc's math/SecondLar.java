import java.util.Scanner;

public class SecondLar {
    static{
        System.out.println("Find the second largest number");
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter three numbers :");
        int num=3;

        while (num!=0) {
            int a=in.nextInt();
            int b=in.nextInt();
            int c=in.nextInt();
            if (a>b &&a<c || a>c && a<b) {
               System.out.println("second largest number"+a); 
            }
            else if (b>a && b<c || b>c && b<a) {
                System.out.println("second largest number"+b);
            }
            else{
                System.out.println("second largest number"+c);
            }
           
        }
    }
}
