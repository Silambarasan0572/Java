import java.util.Scanner;

public class Reverse_loop {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Find the pallinrom number : ");
        int num=cs.nextInt();

         int  num2=num;
          int rem=0; 
         for (int i=0;num>0;i++) {//ro while(num>0)
            rem=rem*10+num%10;
            num=num/10;

         }
         System.out.println(rem);
         if (rem==num2) {
            System.out.println("it's Pallindrome");
         }
         else{
            System.out.println("it's not Pallindrome");
         }
        
    }
}
