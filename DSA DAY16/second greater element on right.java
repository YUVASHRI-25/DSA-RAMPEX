
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            int count = 0;

            ans[i] = -1;

            for (int j = i + 1; j < n; j++) {

                if (nums[j] > nums[i]) {
                    count++;

                    if (count == 2) {
                        ans[i] = nums[j];
                        break;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}