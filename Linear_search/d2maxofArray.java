package Linear_search;

import java.util.Arrays;

public class d2maxofArray {
    public static void main(String[] args) {
        int [][]arr={{7,4,3,2},
                    {18,14,16},
                    {46,96,33}};
        int []ans=find_max(arr);
        System.out.println(Arrays.toString(ans));

    }
    static int []find_max(int [][]arr){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if (arr[i][j]>max) {
                    max=arr[i][j];
                }
            }
        }
        return new int[]{max};
    }
}
