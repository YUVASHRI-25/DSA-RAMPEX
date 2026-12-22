import java.util.*;
public class Main 
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        if(n<=2)
        {
            System.out.print("0");
            return;
        }
        Arrays.sort(arr);
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<=2;i++)
        {
            int diff=arr[n-1-i]-arr[2-i];
            ans=Math.min(ans,diff);
        }
        System.out.print(ans);
    }
}