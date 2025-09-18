package Array;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylistinput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList num=new ArrayList<>(10);
        for(int i=0;i<5;i++){
            num.add(sc.nextInt());
        }
        for(int j=0;j<5;j++){
            System.out.println(num.get(j));
        }
    }
}
