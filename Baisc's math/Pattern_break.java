import java.util.*;
public class Pattern_break {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //bearking statment to loop outside
       System.out.print("Enter your number :");
       int num=sc.nextInt();
       for(int i=1;i<=num;i++){
          System.out.println("Hi");
          if (i==5) {
            System.out.println("STR");
            break;
          }
          System.out.println("Hello");
       }
       System.out.println("Finished");
    }
}
