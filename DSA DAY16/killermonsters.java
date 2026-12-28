
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        StringBuilder ans = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();

            Stack<Integer> st = new Stack<>();

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                while (!st.isEmpty() && st.peek() <= x) {
                    st.pop();
                }

                st.push(x);

                if (i > 0) {
                    ans.append(" ");
                }

                ans.append(st.size());
            }

            ans.append("\n");
        }

        System.out.print(ans);
    }
}
