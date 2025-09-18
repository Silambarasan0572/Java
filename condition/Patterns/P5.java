package condition.Patterns;
public class P5 {
    public static void main(String[] args) {
        int n = 3; // number of rows
        int cols = 9; // total columns for alignment

        for (int i=1;i<=n;i++) {
            for (int j=1;j<=cols;j++) {
                if ((i == 1 && (j == 3 || j == 7)) ||   // row 1
                    (i == 2 && (j == 2 || j == 4 || j == 6 || j == 8)) || // row 2
                    (i == 3 && (j == 1 || j == 5 || j == 9))) { // row 3
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // spaces
                }
            }
            System.out.println();
        }
    }
}
