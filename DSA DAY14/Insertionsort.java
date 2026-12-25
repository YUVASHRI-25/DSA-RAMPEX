import java.util.*;
public class Main 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //float[] arr =new float[n];
        //String[] arr=new String[n];
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();//next(),nextFloat()
        }
        for(int i=1;i<n;i++)
        {
            //string key,flaot key
            int key=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]<key)//arr[j].compareTo(key)<0
            {
                arr[j+1]=arr[j];
                j--;
            }
        arr[j+1]=key;
            for(int k=0;k<n;k++)
            {
                System.out.print(arr[k]+" ");
            }
            System.out.println();
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }

    }
}