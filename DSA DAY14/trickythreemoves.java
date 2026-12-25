
import java.util.*;

public class Main {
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
