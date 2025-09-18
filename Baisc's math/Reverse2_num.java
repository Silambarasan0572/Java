import java.util.Scanner;

public class Reverse2_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num=sc.nextInt();     // 1234
        int ans =0;
        while (num>0) {
            int rem=num%10;
               
                num/=10;

                ans=ans*10+rem;
        }
        System.out.print("Your reverse number :"+ans);
    }
}
