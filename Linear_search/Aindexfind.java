package Linear_search;

import java.util.Arrays;

public class Aindexfind {
            public static void main(String[] args) {
                int [][]arr={{1,2,3,4},
                             {9,8,7},
                             {11,14,10}
                            };
                int target=14;   
                int []ans=find_the(arr, target);   
                System.out.println(Arrays.toString(ans));      
            }
            static int[] find_the(int [][]arr,int taget){
                for(int i=0;i<arr.length;i++){
                    for(int j=0;j<arr.length;j++){
                        if (arr[i][j]==taget) {
                            return new int[]{i,j};
                        }
                    }
                }
                return new int[]{-1,-1};
            }
}
