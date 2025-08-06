import stdlib.StdArrayIO;
import stdlib.StdIn;
import stdlib.StdOut;

public class Alignment {
    //Entry point
    public static void main(String[] args) {
        // Read sequences x and y
        String x = StdIn.readString();
        String y = StdIn.readString();
        
        //StdOut.println(x);
        //StdOut.println(y);


        // Read dimensions of the edit-distance matrix
        //int m = StdIn.readInt();
        //int n = StdIn.readInt();
        //StdOut.printf("edit-distance-%d %d\n",m,n);
        // Read the edit-distance matrix opt using StdArrayIO
        int[][] opt = StdArrayIO.readInt2D();
        int m = opt.length; 
        int n = opt[0].length; 
        
        // Print the edit distance
        //StdOut.println(m);
        //StdOut.println(n);
        StdOut.println(opt[0][0]);
        
        // Recover alignment
        int i = 0, j = 0;
        while (i < m -1  || j < n-1) {
            if (opt[i][j] == opt[i + 1][j] + 2) {
                StdOut.println(x.charAt(i) + " - 2"); // Align x[i] with a gap
                i++;
                //StdOut.printf("test-%d %d\n",i,j);                
            } else if (opt[i][j] == opt[i][j + 1] + 2) {
                StdOut.println("- " + y.charAt(j) + " 2"); // Align y[j] with a gap
                j++;
                //StdOut.println("test1");
            } else {
                int penalty = (x.charAt(i) == y.charAt(j)) ? 0 : 1;
                StdOut.println(x.charAt(i) + " " + y.charAt(j) + " " + penalty);
                i++;
                j++;
                //StdOut.printf("test-%d %d\n",i,j);
            }
        }
        //StdOut.println("test");
        // Handle remaining characters
        while (i < m-1) {
            StdOut.println(x.charAt(i) + "-2");
            i++;
        }
        while (j < n-1) {
            StdOut.println("-" + y.charAt(j) + "2");
            j++;
        }
    }
}
