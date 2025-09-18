package condition;

public class q1 {
    public static void main(String[] args) {
        // find the greatest number in 3
        int a=2;
        int b=1;
        int c=3;
        if (a>=b && c<=a) {
            System.out.print(a);
        }
        else if (b>=a && c<=b) {
                 System.out.print(b);
        } 
        else{
            System.out.print(c);
        }
    }
}
