import java.util.Scanner;

public class occuranence {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        int count=0;
        while (0<num) {
            int rem=num%10;
            if (rem==2) {
                count++;
            }
            num/=10;
        }
        System.out.println(count);
    }
}
