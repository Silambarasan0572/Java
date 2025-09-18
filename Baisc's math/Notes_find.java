import java.util.Scanner;

public class Notes_find {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the User amount :");
        int amount=sc.nextInt();
        int count =0;
        int count100=0;
        int count200=0;
        int count50=0;
        for (int i=1;amount>=0;i++){
            int note500=count+amount/500;
            int note200=count200+amount/200;
            if (amount>=500) {
                System.out.println("500 notes count is: "+(note500+count));
                break;
            }
            else if(amount<500){
                System.out.println("200 notes count is : "+(note200+count200));
                break;
            }
        }
            for(int j=0;amount<=200;j++){
             if (amount<=200) {
               int note100=count+amount/100;
               System.out.println("100 notes count is :"+(note100+count100));
               break;
            }  
        }   
            for(int k=0;amount<=100;k++){
                 if (amount<=100) {
                    int note50=count50+amount/50;
                   System.out.println("50 notes count is :"+(note50+count50));
                   break;
                }
                else{
                    System.out.println("! You can't withdraw your amount give me minimum 50Rs !");
                }
            }
               
            }
        }

    

