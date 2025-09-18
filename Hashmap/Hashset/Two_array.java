package Hashmap.Hashset;

import java.util.Arrays;
import java.util.HashSet;

public class Two_array {
    public static void main(String[] args) {
        //union array sorted problem 
        int []arr1={1,2,3,4,5};
        int []arr2={2,3,4,5};
        HashSet <Integer> list=new HashSet<>();

        //frist array value adding 
            for(int i=0;i<arr1.length;i++){
                list.add(arr1[i]);
            }

        //second array value adding
        for(int i=0;i<arr2.length;i++){
            list.add(arr2[i]);
        }
        //convert into Hashset to array
       int[]union=new int[list.size()];
        int n=0;//index increasing
        for(int num:list){
                union[n++]=num;
        }
        //print the union array
        System.out.println(Arrays.toString(union));

    }
}
