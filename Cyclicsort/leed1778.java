package Cyclicsort;

import java.util.Arrays;

public class leed1778 {

    public static void main(String[] args) {
        String[][] items={{"s","v","b"},
                         {"s","ss","str"},
                         {"s","v","b"}};
       String []ans= find(items);
        System.out.println(Arrays.toString(ans));
    }
    static String [] find(String[][] items){
       String name="ss";
       
       int num=items.length;
        for(int i=0;i<items.length;i++){
            for(int j=0;j<items.length;j++){
              if (name.equals(num)) {
                  System.out.println(j);
                }
                if (items[i][j]==items[0][0]&&name.equals(items[i][j])) {
                    return new String[]{items[i][j]};
                }
            }
        }
        return new String[]{"0"};
    }
}
