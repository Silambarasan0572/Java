package Patterns;

public class P32 {

        public static void main(String[] args) {
            int n=5;
            char value='E';
            for(int i=0;i<n;i++){
                char num=value;
                for(int j=0;j<=i;j++){
                    System.out.print(" "+num);
                  num++;
                }
                 value-=1;
                System.out.println();
            }
        }
}