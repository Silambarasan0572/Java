import java.util.Scanner;

public class Short_cricuit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a short number value 1 : ");
        int number1 = sc.nextShort();
        System.out.println("Enter a short number value 2 : ");
        int number2 = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter a short cricuit operator : ");
        String operator = sc.nextLine();
        switch (operator) {
            case "&&":
                System.out.println((number1 > number2));
                break;
                case "||":
                    System.out.println((number1 < number2));
        }

    }
}
