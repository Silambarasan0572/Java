import java.util.Scanner;

public class Weekday {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int num=in.nextInt();
        switch (num) {
            case 1,2,3,4,5:
            System.out.print("Working days");
                
                break;
        case 6,7:
        System.out.println("Holidays");
        break;

            default:

                break;
        }
    }
}
