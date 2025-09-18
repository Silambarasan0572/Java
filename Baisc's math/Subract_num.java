import java.util.Scanner;

public class Subract_num {
    static{
        System.out.println("Find the Subract number value ");
        }
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Enter your product value : ");
        int input=cs.nextInt();
        int product=1;
        int sum=0;
        while (input>0) {
            int lastdigit=input%10;
            product*=lastdigit;
            sum+=lastdigit;
            input =input/10;
        }
        System.out.println(product-sum);
        
        


    }
}
