import java.util.Scanner;

public class vowals_if_else {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String string = sc.nextLine();
        System.out.println((int)string.charAt(0));
      for (int i=0;i<string.length();i++){
          if ((string.charAt(i)>='a' &&  string.charAt(i)<='z') || (string.charAt(i)>='A' &&  string.charAt(i)<='Z')){
              System.out.println("Vowels");
          }
          else if (string.charAt(i)>='0' &&  string.charAt(i)<='9'){
              System.out.println("Number");
          }
          else {
              System.out.println("Constant");
          }
          }
    }
}
