import java.util.*;

class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for(int i = 0; i < n; i++)
        {
            nums[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] < 0 && k > 0)
            {
                nums[i] = -nums[i];
                k--;
            }
        }

        if(k % 2 == 1 && n > 0)
        {
            Arrays.sort(nums);
            nums[0] = -nums[0];
        }

        long sum = 0;

        for(int i = 0; i < nums.length; i++)
        {
            sum = sum + nums[i];
        }

        System.out.println(sum);
    }
}