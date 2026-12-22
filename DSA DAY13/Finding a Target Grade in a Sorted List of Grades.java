
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] arr = new char[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.next().charAt(0);
        }

        char target = sc.next().charAt(0);

        int low = 0;
        int high = n - 1;
        int found = -1;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            System.out.println(mid + ":Grade " + arr[mid]);

            if(arr[mid] == target)
            {
                found = mid;
                break;
            }
            else if(arr[mid] < target)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }

        if(found != -1)
        {
            System.out.println("Grade found at index " + found);
        }
        else
        {
            System.out.println("Grade not found");
        }
    }
}
