
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[] arr = new int[r * c];

        for(int i = 0; i < r * c; i++)
        {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for(int i = 0; i < r * c; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
