
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count=0;
        for(int i=0;i<n;i++)
        {
            
            int even=0;
            int odd=0;
            for(int j=i;j<n;j++)
            {
                if((j-i)%2==0)
                {
                    even+=arr[j];
                }
                else
                {
                    odd+=arr[j];
                }
                if(even==odd)
                {
                    System.out.println("Subarray from" +" "+ i+" "+ "to" +" "+ j);
                    count++;
                }
            }
        }
        System.out.print(count);
    }
}
