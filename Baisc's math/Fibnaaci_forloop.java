import java.util.Scanner;

public class Fibnaaci_forloop {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Enter you how Fibnaaci number needed : ");
        int num=cs.nextInt();
        int first=0;
        int second=1;
        int count =2;

        System.out.print(first+" ");
        System.out.print(second+" ");
        // for(int i=1;i<=num;i++){  
        //     int third=first+second;  
        //    System.out.print(third+" ");
        //    first=second;
        //    second=third;
          
            
           
        // }
        while (count<=num) {
            int temp=second;
            second=second+first;
            first=temp;
            count++;
             System.out.print(" "+second);
        }
       
        
    }
}
