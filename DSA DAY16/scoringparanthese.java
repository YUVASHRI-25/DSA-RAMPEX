
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        Stack<Long> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '(') 
            {

                st.push(0L);

            } 
            else 
            {

                long sum = 0;

                while (st.peek() != 0) 
                {
                    sum += st.pop();
                }

                st.pop();

                if (sum == 0) 
                {
                    st.push(1L);
                } 
                else 
                {
                    st.push(2 * sum);
                }
            }
        }

        long ans = 0;

        while (!st.isEmpty()) 
        {
            ans += st.pop();
        }

        System.out.println(ans);

        sc.close();
    }
}
