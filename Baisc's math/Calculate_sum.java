import java.util.Scanner;

public class Calculate_sum {
    public static void main(String[] args) {
      Scanner cs=new Scanner(System.in);
        while (true) {
            System.out.print("Enter the A value of : ");
            int a=cs.nextInt();
            System.out.print("Enter the B value of : ");
            int b=cs.nextInt();
            System.out.print("Enter the any operator : ");
            char operator=cs.next().charAt(0);
            switch (operator) {
                case '+':
                    System.out.print("Your addition value is : "+(a+b));
                    break;
                    case '-':
                    System.out.print("Your subract value is : "+(a-b));
                    break;    
                    case '*':
                    System.out.print("Your multiplie value is : "+(a*b));
                    break;
                    case '/':
                    System.out.print("Your divided value is : "+(a/b));
                    break;
            
                default:
                    break;
            }
        }
    }
}
