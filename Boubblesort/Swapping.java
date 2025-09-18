package Boubblesort;

import java.util.Arrays;

public class Swapping {
    public static void main(String[] args) {
        int []arr={4,5,2,3,1};
        Boubblesort(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static int Boubblesort(int []arr){
        boolean Swap;//it will we use the don't i is go to check again and again 
                        //and also main it will reduces the time complexity 
            for(int i=0;i<arr.length;i++){
                Swap =false;
                for(int j=1;j<arr.length-i;j++){
                    if (arr[j]<arr[j-1]) {//here will dicrease by index's 
                        int temp=arr[j];
                        arr[j]=arr[j-1];
                        arr[j-1]=temp;
                        Swap =true;
                    }
                }
                if (!Swap) {
                    break;
                }
            }
            return -1;
    }
}
