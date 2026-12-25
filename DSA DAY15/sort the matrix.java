
/*import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[] arr = new int[r * c];

        for(int i = 0; i < r * c; i++)
        {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for(int i = 0; i < r * c; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}*/

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] arr = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int[] temp = new int[r * c];

        int k = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                temp[k++] = arr[i][j];
            }
        }
        Arrays.sort(temp);
        k = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(temp[k++] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}


