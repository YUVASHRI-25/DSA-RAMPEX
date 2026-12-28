
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];
        int[] target = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            target[i] = sc.nextInt();
        }

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            st.push(target[i] - nums[i]);
        }

        int inc = 0;
        int dec = 0;
        int prev = 0;

        while (!st.isEmpty()) {

            int curr = st.pop();

            if (curr > prev) {
                inc += curr - prev;
            }

            if (curr < prev) {
                dec += prev - curr;
            }

            prev = curr;
        }

        System.out.println(Math.max(inc, dec));
    }
}
