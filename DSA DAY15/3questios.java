import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        long[] dp = new long[target + 1];

        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            for (int j = target; j >= arr[i]; j--) {
                dp[j] += dp[j - arr[i]];
            }
        }

        System.out.println(dp[target]);
    }
}
/*import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 0) {
            System.out.println(0);
            return;
        }

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int start = nums[0];

        for (int i = 1; i <= n; i++) {

            if (i == n || (long) nums[i] - nums[i - 1] != 1) {

                if (start == nums[i - 1]) {
                    System.out.print(start);
                } else {
                    System.out.print(start + "->" + nums[i - 1]);
                }

                if (i < n) {
                    System.out.print(" ");
                    start = nums[i];
                }
            }
        }
    }
} */
/*
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        long max = Long.MIN_VALUE;

        for(int i = 1; i < (1 << n); i++)
        {
            long product = 1;

            for(int j = 0; j < n; j++)
            {
                if((i & (1 << j)) != 0)
                {
                    product *= arr[j];
                }
            }

            max = Math.max(max, product);
        }

        System.out.print(max);
    }
}
 */