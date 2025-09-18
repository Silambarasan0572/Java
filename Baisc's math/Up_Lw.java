import java.util.Scanner;

public class Up_Lw {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the ahapatical : ");
        char ch=sc.next().charAt(0);
        if (ch>='A' && ch<'Z') {
            System.out.println("Uppercase");
        }
        else if (ch>'a'&&ch <'z') {
            System.out.println("Lowercase");
        } 
        else{
            System.out.println("it's numarical");
        }
        
    }
}
