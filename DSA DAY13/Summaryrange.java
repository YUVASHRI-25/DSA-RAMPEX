import java.util.*;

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
}