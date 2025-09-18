import java.util.Scanner;

public class palli {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int num=in.nextInt();
        //check 
        int ans=num;
        int Reverse=0;
        while (num>0){
            int rem=num%10;
            Reverse=Reverse*10+rem;
            num=num/10;
        }
        if (ans==Reverse) {
            System.out.print("Pallirom number");
        }
        else{
            System.out.println("NOT Pallirom number");
        }
    }
}
