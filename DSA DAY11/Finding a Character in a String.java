
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s=sc.next();
        char target=sc.next().charAt(0);
        int index=-1;
        for(int i=0;i<s.length();i++)
        {
            System.out.println(i+":"+s.charAt(i));
            if(s.charAt(i)==target)
            {
                index=i;
                break;
            }
        }
        
        if(index!=-1)
        {
            System.out.print("Target found "+index);
        }
        else{
            System.out.print("not");
        }
    }
}
