import java.util.Scanner;

public class Anagram {
    static{
        System.out.println("Find the anagram");
    }
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Enter your str1 : ");
        String str1=cs.nextLine();
        System.out.print("Enter the str2 : ");
        String str2=cs.nextLine();
        int s1=str1.length();
        int s2=str2.length();
        int count=0;
        char a =' ';
        for(int i=0;i<s1;i++){
            a=str1.charAt(i);
            if (a==s1) {
                System.out.println("it's a Anagram");
            }
            else{
                System.out.println("it's not Anagram");
            }
        }
    }
}
