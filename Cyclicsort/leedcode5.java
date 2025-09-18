package Cyclicsort;

public class leedcode5 {
    public static void main(String[] args) {
        String sent="leedcode";
        int num=sent.length();
        int count=26;
        for(int i=0;i<num;i++){
       if (num>count) {
            count++;  
            System.out.print(true);
       }
       else{
        System.out.print(false);
       }
    }
}
}
