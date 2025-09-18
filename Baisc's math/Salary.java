import java.util.Scanner;
public class Salary {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Enter your salary amount : ");
        int salary=cs.nextInt();
        if (salary>10000) {
            System.out.print("Your salary bouns amount added :"+(salary+2000));
        }
        else if (salary<=10000) {
            System.out.print("Your salary bouns amount added : "+(salary+1000));
        }
    }
}
