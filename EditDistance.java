import stdlib.StdIn;
import stdlib.StdOut;

public class EditDistance {
    //Entry point
    public static void main(String[] args) {
        // We will first ead input sequences
        String x = StdIn.readString();
        String y = StdIn.readString();
        
        int m = x.length();
        int n = y.length();
        int[][] opt = new int[m + 1][n + 1];

        // This will Initialize the last column
        for (int i = 0; i <= m; i++) {
            opt[i][n] = 2 * (m - i);
        }
        
        // And this will Initialize the last row
        for (int j = 0; j <= n; j++) {
            opt[m][j] = 2 * (n - j);
        }
        
        // Compute edit distance using dynamic programming
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int match = opt[i + 1][j + 1] + (x.charAt(i) == y.charAt(j) ? 0 : 1);
                int gapX = opt[i + 1][j] + 2;
                int gapY = opt[i][j + 1] + 2;
                opt[i][j] = Math.min(match, Math.min(gapX, gapY));
            }
        }
        
        // Print the sequences
        StdOut.println(x);
        StdOut.println(y);
        StdOut.printf("%d %d\n", m + 1, n + 1);
        
        // Print the matrix and overall output
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (j < n) {
                    StdOut.printf("%3d ", opt[i][j]);
                } else {
                    StdOut.printf("%3d\n", opt[i][j]);
                }
            }
        }
    }
}
