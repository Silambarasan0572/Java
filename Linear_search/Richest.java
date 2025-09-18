package Linear_search;

public class Richest {
    public static void main(String[] args) {
        int [][]accounts={{1,2,3},{1,2,3}};
        int ans=RCW(accounts);
        System.out.println(ans);
   
    }
    static int RCW(int [][]accounts){
         int ans=-1;
        for(int i=0;i<accounts.length;i++){
            int sum=0;
            for(int j=0;j<accounts[i].length;j++){
                sum+=accounts[i][j];
            }
            if(sum>ans){
            ans=sum;
            }
           }
             return ans;
        }
    }

