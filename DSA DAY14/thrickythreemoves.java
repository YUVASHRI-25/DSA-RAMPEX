
import java.util.*;

public class thrickythreemoves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n <= 3) {
            System.out.println(0);
            return;
        }

        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i <= 3; i++) {
            int diff = arr[n - 1 - i] - arr[3 - i];
            minDiff = Math.min(minDiff, diff);
        }

        System.out.println(minDiff);
    }
}
/* chocolate
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int m = sc.nextInt();

        if (m > n) {
            System.out.println("The number of students cannot be more than the number of packets.");
            return;
        }

        if (m == 0 || n == 0) {
            System.out.println("Minimum difference is 0");
            return;
        }

        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i <= n - m; i++) {
            int diff = arr[i + m - 1] - arr[i];

            if (diff < minDiff) {
                minDiff = diff;
            }
        }

        System.out.println("Minimum difference is " + minDiff);
    }
}*/
/*

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            int evenSum = 0;
            int oddSum = 0;

            for (int j = i; j < n; j++) {

                if ((j - i) % 2 == 0) {
                    evenSum += arr[j];
                } else {
                    oddSum += arr[j];
                }

                if (evenSum == oddSum) {
                    System.out.println("Subarray from " + i + " to " + j);
                    count++;
                }
            }
        }

        System.out.println("Number of subarrays : " + count);
    }
}
 */
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {

            if (i % 2 == 0) 
            {

                if (arr[i] < arr[i + 1]) 
                {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }

            } 
            else 
            {

                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
 */


/*import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n <= 2) {
            System.out.println(0);
            return;
        }

        Arrays.sort(arr);
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i <= 2; i++) {
            int diff = arr[n - 1 - i] - arr[2 - i];
            ans = Math.min(ans, diff);
        }
        System.out.println(ans);
    }
}*/


