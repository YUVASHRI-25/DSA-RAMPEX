
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        long total=0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            long temp=Math.abs((long)arr[i]);
            while(temp>0)
            {
                total+=temp%10;
                temp=temp/10;
            }
        }
        for(int i=0;i<n;i++)
        {
            arr[i]+=total;
        }
        Arrays.sort(arr);
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
