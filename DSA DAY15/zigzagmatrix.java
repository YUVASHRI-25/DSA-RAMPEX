
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int row = 0, col = 0;
        boolean up = true;

        while (row < n && col < m) 
        {
            System.out.print(arr[row][col] + " ");

            if (up) 
            {
                if (col == m - 1) 
                {
                    row++;
                    up = false;
                } 
                
                else if (row == 0) {
                    col++;
                    up = false;
                } 
                else {
                    row--;
                    col++;
                }
            } 
            else 
            {
                if (row == n - 1) {
                    col++;
                    up = true;
                } else if (col == 0) {
                    row++;
                    up = true;
                } else {
                    row++;
                    col--;
                }
            }
        }
        
        
        
    }
}
