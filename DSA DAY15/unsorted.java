
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] temp=new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
            temp[i]=arr[i];
        }
        Arrays.sort(temp);

        int start = -1;
        int end = -1;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] != temp[i])
            {
                if(start == -1)
                {
                    start = i;
                }
                end = i;
            }
        }

        if(start == -1)
        {
            System.out.print(0);
        }
        else
        {
            System.out.print(end - start + 1);
        }
    }
}
