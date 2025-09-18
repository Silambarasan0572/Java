import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class array_marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the student marks : ");
         int n = sc.nextInt();
         int marks[]=new int[n];
         for (int i=0;i<=marks.length;i++){
             if (marks[i]>=90 && marks[i]<=100){
                 System.out.println("Grade is O");
                 break;
             }
             else if (marks[i]>=80 && marks[i]<90){
                 System.out.println("Grade is A");
                 break;
             }
             else if (marks[i]>=70 && marks[i]<80){
                 System.out.println("Grade is B");
                 break;
             }
             else if (marks[i]>=60 && marks[i]<70){
                 System.out.println("Grade is C");
                 break;
             }
             else if (marks[i]>=50 && marks[i]<60){
                 System.out.println("Grade is U");
                 break;
             }
//             else{
//                 System.out.println("Your need to study");
//                 break;
//             }

         }
        }
    }
