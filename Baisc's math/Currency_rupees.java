import java.util.Scanner;

public class Currency_rupees {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        while (true) {
            System.out.print("Enter the currency amount : ");
            int currency=cs.nextInt();
            double rupee=currency*83.77;
            System.out.println("Your indian amount is : "+(rupee));
            
        

        }
    }
}
