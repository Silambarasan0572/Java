import java.util.Scanner;

public class TeillX {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        while (true) {
             System.out.print("Enter the number or if you want to stop the progrem 'X':");
            int sum=0;
            char name=obj.next().charAt(0);
             if (name>='a'& name<='z'||name>='A' && name<='Z') {
            System.out.println("the program is stop");
            break;
        }
        else if (name>'1') {
            System.out.println("Enter the two input value : ");
            int n1=obj.nextInt();
            int n2=obj.nextInt();
            sum=n1+n2;
            System.out.print("your sum is :"+sum);

        }
        }
    }
}
