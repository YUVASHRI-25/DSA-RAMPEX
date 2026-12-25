/*import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        char target=sc.next().charAt(0);
        int index=-1;
        for(int i=0;i<str.length();i++)
        {
            System.out.println(i+":"+str.charAt(i));
            if(str.charAt(i)==target)
            {
            index=i;
            break;
            }
        }
        if(index!=-1)
        {
            System.out.println("found"+index);
        }
        else
        {
            System.out.print("no");
        }
    }
}*/

/*import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        long target = sc.nextLong();
        int index = -1;

        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");

            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.print("Target ISBN found at index " + index);
        } else {
            System.out.print("ISBN number not found");
        }
    }
}





import java.util.*;

public class Main
{
    static int linearSearch(double[] arr, int n, double target)
    {
        for(int i = 0; i < n; i++)
        {
            if(arr[i] == target)
            {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double[] arr = new double[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextDouble();
        }

        double target = sc.nextDouble();

        for(int i = 0; i < n; i++)
        {
            System.out.printf("%d:%.2f%n", i, arr[i]);
        }

        int index = linearSearch(arr, n, target);

        if(index != -1)
        {
            System.out.println("Target balance found at index " + index);
        }
        else
        {
            System.out.println("Balance not found");
        }

        sc.close();
    }
}
*/
