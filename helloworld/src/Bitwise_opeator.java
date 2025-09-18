import java.util.Scanner;

public class Bitwise_opeator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("Enter b number: ");
        int b = sc.nextInt();
        System.out.println("Enter the bitwise operator :");
       char op = sc.next().charAt(0);
        switch (op) {
            case '&':
                System.out.println(a&b);
                break;
                case '|':
                    System.out.println(a|b);
                    break;
                    case '^':
                        System.out.println(a^b);
                        break;
                       default:
                           System.out.println("Invalid operator");
                            break;

        }
    }
    }
