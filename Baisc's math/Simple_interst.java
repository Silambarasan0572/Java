import java.util.Scanner;

public class Simple_interst {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Find the simple interst!\n"+"give the principle, total and rate :");  
        int p=obj.nextInt();
        int t=obj.nextInt();
        int r=obj.nextInt();
       System.out.print("your simple interst :"+(p*t*r/100));
    }
}
