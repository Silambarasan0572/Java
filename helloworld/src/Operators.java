import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {
        //Arithmetic Opeartor  + , _ ,* ,/ ,%
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Enter b number");
        int num2 = sc.nextInt();
        System.out.println("Enter the operator : ");
        char operator = sc.next().charAt(0);
        switch (operator) {
            case '+':
                System.out.println(num + num2);
                break;
                case '-':
                    System.out.println(num - num2);
                    break;
                    case '*':
                        System.out.println(num * num2);
                        break;
            case '/':
                System.out.println(num / num2);
                break;
                case '%':
                    System.out.println(num % num2);
                    break;
                default:
                    System.out.println("Invalid operator");
        }
//        //Compound assignment
//        int a=10;
//        a+=3;
//        System.out.println(a);
//        //Increment Decrement Opeators ,++a==Pre increment ,a++Post increment
//
//        int a=3;
//        int b=4;
////        int c=a+b + a++ + b++ + ++a + ++b;
////        int c=a++ + b++ + ++a + ++b + ++a + ++b;
//        int c=++a + ++b + a++ + b++ + a++ + b++ + ++a + ++b;
        int a=15;
        a=a++ + ++a;
        System.out.println(a);
//
//        System.out.println(c);
        // Relantional Opeators < , > ,== , != , >= ,<=
//        int a=20;
//        int b=30;
//        boolean c=a!=b;
//        System.out.println(c);

    }
}
