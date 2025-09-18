package Cyclicsort;

import java.util.Arrays;

public class leed4 {
    public static void main(String[] args) {
        int []nums={0,1,2,3,4};
        int []index={0,1,2,2,1};
        int[] target = new int[nums.length];
        int size = 0; // Keeps track of how many elements are in target

        for (int i = 0; i < nums.length; i++) {
            int idx = index[i];
            // Shift elements to the right from idx to size-1
            for (int j = size - 1; j >= idx; j--) {
                target[j + 1] = target[j];
            }

            // Insert nums[i] at index[i]
            target[idx] = nums[i];
            size++;
        }

        System.out.println(target);
    }


    }  
