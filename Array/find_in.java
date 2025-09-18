package Array;

import java.util.Scanner;

public class find_in {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String name="simbu";
        String name2="m";
        int find_index=name.length();
     for(int i=0;i<find_index;i++){  
        if (name2.equals(name.charAt(i)+"")) {
            System.out.println(i);
        }
      }
     int[]arr={1,2,3,4};
     for(int i=0;i<arr.length;i++){
        System.out.println(i);
     }

    }  
    
}
