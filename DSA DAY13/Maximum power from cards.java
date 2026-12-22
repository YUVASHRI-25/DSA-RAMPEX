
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
