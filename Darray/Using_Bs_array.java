package Darray;

import java.util.Arrays;

public class Using_Bs_array {
    public static void main(String[] args) {
        int [][]arr={{1,2,3},
                     {4,5,6},
                     {7,8,9}};
                     System.out.println(Arrays.toString(search(arr, 1)));
    }
    static int[] Binear_Search(int [][]arr,int row,int Cst,int CEd,int target){
        while (Cst<CEd) {
            int mid=Cst+(CEd-Cst)/2;
            if (arr[row][mid]==target) {
                return new int[]{row,mid};
            }
            if (arr[mid][row]>target) {
                CEd=mid-1;
            }
            else{
                Cst=mid+1;
            }
           
        }
         return new int[]{-1,-1};
    }
    static int[] search(int[][]arr,int target){
            int r=arr.length;
            int c=arr[0].length;
            if (r==1) {
                return Binear_Search(arr, r, c, c-1, target);
            }
            int rSt=0;
            int rEd=r-1;
            int cMid=c/2;
            while (rSt<(rEd-1)) {
                int mid=rSt+(rEd-rSt)/2;
                if (arr[mid][cMid]==target) {
                    return new int[]{mid,cMid};
                }
                if (arr[mid][cMid]>target) {
                    rEd=mid;
                }
                else{
                    rSt=mid;
                }

            }
            // now we have two rows
            //check wherther the target is the cols 2 rows
            if (arr[rSt][cMid]==target) {
                return new int[]{rSt,cMid};
            
            }
            if (arr[rSt+1][cMid]==target) {
                return new int[]{rSt,cMid};
            }
            // search in 1st half
            if (target <= arr[rSt][cMid-1]) {
                return Binear_Search(arr, r, 0, cMid-1, target);
                
            }
            // search in 2st half
            if (target >= arr[rSt][cMid+1] && target <=arr[rSt][c-1]) {

                 return Binear_Search(arr, r, cMid+1, c-1, target);
            }

            // search in 3st half
            if (target <= arr[rSt+1][cMid-1]) {
                return Binear_Search(arr, r+1, 0, cMid-1, target);
            }
            // search in 4st half
            else{
                 return Binear_Search(arr, r+1, cMid+1, c-1, target);
            }
    }
    
}
