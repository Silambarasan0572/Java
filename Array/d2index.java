package Array;

import java.util.Arrays;

public class d2index {
    public static void main(String[] args) {
        int [][]nums={{1,2,3},
                      {4,5,6},
                      {8,9,10}};
                    int target=6;
                System.out.println(Arrays.toString(ans(nums, target)));
     
    }
    static int[] ans(int [][]arr,int target){
       for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length;j++){
            if (arr[i][j]==target) {
            return new int[]{i,j};
            }
        }
      }   
      return new int[]{-1,-1};           
    }
}
