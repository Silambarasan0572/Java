package Cyclicsort;

import java.util.Arrays;

public class leedcode1 {
    public static void main(String[] args) {
        int []candies={2,3,5,1,3};
        int extraCandies=3;
         int i = 0;
        // Step 1: Find the current maximum number of candies
        int max = 0;
        while (i < candies.length) {
            if (candies[i] > max) {
                max = candies[i];
            }
            i++;
        }

        // Step 2: Reset i and check for each kid
        i = 0;
        while (i < candies.length) {
            int sum = candies[i] + extraCandies;
            if (sum >= max) {
                System.out.print("[true]");
            } else {
                System.out.print("[false]");
            }
            i++;
        }
    }
    }

