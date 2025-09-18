package Array;

import java.util.Arrays;

public class Duplicate {

    public static void main(String[] args) {
         //       0,1,2,3,4,5
        int[]arr={1,2,3,2,1,3};
        Duplicates(arr);
    //     for(int s=0;s<arr.length-1;s++){
    //         for(int j=0;j<arr.length-1;j++){
    //             if (arr[j]>arr[j+1]) {
    //                 int temp=arr[j];
    //                 arr[j]=arr[j+1];
    //                 arr[j+1]=temp;
    //             }
    //         }
    //     }
    //     System.out.println(Arrays.toString(arr));
    //     int n=arr.length;
    //     int i=0;
    //    for(int j=0;j<n-1;j++){
    //     if (arr[j]!=arr[j+1]) {
    //         arr[i++]=arr[j];
    //     }
    //    }
    //    arr[i++]=arr[n-1];
    //    for(int k=0;k<i;k++){
    //         System.out.println(arr[k]+" ");
    //    }
       
    }
    static void Duplicates(int []n){
        for(int i=0;i<n.length-1;i++){
            for(int j=0;j<n.length-1;j++){
                if (n[j]>n[j+1]) {
                    int temp=n[j];
                    n[j]=n[j+1];
                    n[j+1]=temp;
                }
            }
        }
        int sort=n.length;
        int i=0;
        for(int j=0;j<sort-1;j++){
         if (n[j]!=n[j+1]) {
            n[i++]=n[j];
         } 
    }
    n[i++]=n[sort-1];
    for(int k=0;k<i;k++){
        System.out.print(n[k]+" ");
    }
}
}