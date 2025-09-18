package Patterns;

public class P34 {
    
    public static void main(String[] args) {
        char ch='E';
        for(char i=ch;i>='A';i--){
            for(char j=i;j>='A';j--){
                System.out.print(" "+j);
            }
            System.out.println();
        }
        
    }
}
