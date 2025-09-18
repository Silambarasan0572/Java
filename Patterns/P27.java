package Patterns;
     public class P27 {
    public static void main(String[] args) {
        int n = 4;
        int num = 1;

        // First, calculate how many numbers are in the pattern total: n * (n + 1)
        int totalNums = n * (n + 1);
        int rightStart = totalNums-3; // Right side starts from here

        // For tracking the starting point of right part
        int tempRight = rightStart;

        for (int i = 0; i < n; i++) {
            // Print leading spaces
            for (int s = 0; s < i * 2; s++) {
                System.out.print(" ");
            }

            // Left side numbers
            int leftCount = n - i;
            for (int j = 0; j < leftCount; j++) {
                System.out.print(num++ + " ");
            }
System.out.print(" ");
            // Calculate right side starting point for this row
            int rightNum = tempRight;
            for (int j = 0; j < leftCount; j++) {
                System.out.print(rightNum++ + " ");
                if (rightNum==16) {
                    tempRight+=1;
                }
                else if (rightNum==13) {
                    tempRight+=2;
                }
            }

            // Move tempRight for next row
            tempRight -= 3;

            // New line
            System.out.println();
        }
    }
}