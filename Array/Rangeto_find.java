package Array;

import java.util.Arrays;

public class Rangeto_find {
        public static void main(String[] args) {
            int[] nums={4,5,3,2,6,7};
            higher(nums, 1, 2);

            
        }
        static void higher(int []arr ,int start ,int end){
            int max=arr[start];
            for(int i=start;i<end;i++){
                if (arr[i]>max) {
                    max=arr[i];
                   
                }
               
            }
           System.out.println("Your largest number is :"+max);
        }
}