
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int low=0;
        int high=10000;
        while(low<high)
        {
            int mid=(low+high)/2;
            long carry=0;
            boolean possible=true;
            for(int i=n-1;i>=0;i--)
            {
                long cuurent=arr[i]+carry;
                if(cuurent>mid)
                {
                    carry=cuurent-mid;
                }
                else
                {
                    carry=0;
                }
            }
            if(carry==0)
            {
                high=mid;
            }
            else
            {
                low=mid+1;
            }
        }
        System.out.print(low);
    }
}
