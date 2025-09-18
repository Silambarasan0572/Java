package Binear_Search;

public class sumOfarray {
    public static void main(String[] args) {
        int []nums={7,2,5,8,10};
        System.out.println(findsum(nums, 02));
        
    }
    static int findsum(int []nums,int m){
               int start=0;
               int end=0;
     for(int i=0;i<nums.length;i++){
        start=Math.max(start,nums[i]);
        end+=nums[i];

     }
     while(start<end){
        int mid=start+(end-start)/2;
        int sum=0;
        int count=1;
        for(int num:nums){
            if(sum+num>mid){
                sum=num; 
                count++;
            }
            
            else{
                sum+=num;
            }
        }
        if(count>m){
            start=mid+1;

        }
        else{
            end=mid;
        }
     }
     return end;

    }
               
    }
