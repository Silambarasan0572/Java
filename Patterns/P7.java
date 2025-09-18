package Patterns;

import Darray.sortedByBs;

public class P7 {
    public static void main(String[] args) {
     //      int n=5;

    //    for(int i=0;i<n;i++){
    //         for(int space=n;space>n-i;space--){
    //             System.out.print(" ");
    //         }
    //         for(int j=1;j<=n-i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //    }
    p7(5);
    }
    static void p7(int n){
        for(int i=0;i<n;i++){
            for(int s=n;s>n-i;s--){
                System.out.print(" ");
            }
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    }
