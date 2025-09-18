import java.util.Scanner;

public class Armstrong_num {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("find the armstrong number : ");
        int num=cs.nextInt();
        int num2=num;
        int ARM=0;
        while (num>0) {
            int REM=num%10;
            num=num/10;
             ARM=ARM+(REM*REM*REM);
         
        }
        if (ARM==num2) {
            System.out.println("armstrong : "+ARM);
        }
        else{

            System.out.println("not armstrong");
        }
    }
}
