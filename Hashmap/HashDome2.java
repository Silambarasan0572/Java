package Hashmap;

import java.util.Arrays;
import java.util.HashMap;

public class HashDome2 {
   public static void main(String[] args) {
    int []arr={1,1,2,2,3,4,4};
     HashMap <Integer,Integer> map=new HashMap<>();
     int n=0;
        for(int i=0;i<arr.length;i++){
           if (arr[i]!=n) {
               i++;
           }
           else{
            arr[i]=arr[i];
           }
        }
        System.out.println(Arrays.toString(arr));
   }
}
