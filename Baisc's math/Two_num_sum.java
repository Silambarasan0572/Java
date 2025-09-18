import java.util.*;
public class Two_num_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char cha='x';
    
        while (true) {
            System.out.println("if you want to stop means press X : ");
                cha=sc.next().charAt(0);
            if(cha==cha){
                 break;
            }

            System.out.print("Enter the first number : ");
            int f_num=sc.nextInt();
            System.out.print("Enter the second number : ");
            int s_num=sc.nextInt();
            int sum=f_num+s_num;
            System.out.println("your sum is : "+sum);
          
        }
    }
}
