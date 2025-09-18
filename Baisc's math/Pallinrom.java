import java.util.Scanner;

public class Pallinrom {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Find the pellienrom : ");
        String name=cs.nextLine();
        
        String name2=name;
        //Reverse the string
        String Reverse="";
        int namelength=name.length()-1;
           for (int i=namelength;i>=0;i--) {
               Reverse+=name.charAt(i);
            }
            System.out.println(Reverse);
            if (name2.equals(Reverse)) {
                System.out.println("its pallindrome");
            }
            else{
                System.out.println("it's not a pallindrome");

            }
           
           }
           
        }

    
