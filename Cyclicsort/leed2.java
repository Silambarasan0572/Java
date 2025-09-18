package Cyclicsort;

public class leed2 {
    public static void main(String[] args) {
        //          0 1 2 3 4 5
        int []nums={1,1,1,1};
                int ans=0;
        int[] result=new int[101];
        for(int i=0;i<nums.length;i++){
            ans+=result[nums[i]];
            result[nums[i]]++;
        }
        System.out.println(ans);
    }
    }
