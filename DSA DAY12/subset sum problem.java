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
        long[] dp=new long[target+1];
        dp[0]=1;
        for(int i=0;i<n;i++)
        {
            for(int j=target;j>=arr[i];j--)
            {
                dp[j]+=dp[j-arr[i]];
            }
        }
        System.out.print(dp[target]);
    }
}