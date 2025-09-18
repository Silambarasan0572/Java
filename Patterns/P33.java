package Patterns;

public class P33 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 'a'; // Start from 'a'

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                // Determine whether to print uppercase or lowercase
                if ((i + j) % 2 == 0) {
                    // Even index sum: lowercase
                    System.out.print(Character.toLowerCase(ch) + " ");
                } else {
                    // Odd index sum: uppercase
                    System.out.print(Character.toUpperCase(ch) + " ");
                }
                ch++;
            }
            System.out.println();
        }
    }
}
