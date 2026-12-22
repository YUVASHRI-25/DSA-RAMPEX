
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int m=sc.nextInt();
        if(m>n)
        {
            System.out.print("no");
            return;
        }
        if(m==0||n==0)
        {
            System.out.print("yes");
            return;
        }
        Arrays.sort(arr);
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n-m;i++)
        {
            int diff=arr[i+m-1]-arr[i];
            if(diff<min)
            {
                min=diff;
            }
        }
        System.out.print("Minimum difference is "+ min);
    }
}
