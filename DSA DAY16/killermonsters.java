
import java.util.*;

public class killermonsters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            Stack<Integer> st = new Stack<>();
            int[] ans = new int[n];

            for (int i = 0; i < n; i++) {
                int strength = sc.nextInt();

                while (!st.isEmpty() && st.peek() <= strength) {
                    st.pop();
                }

                st.push(strength);

                ans[i] = st.size();
            }

            for (int i = 0; i < n; i++) {
                System.out.print(ans[i]);

                if (i < n - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}
