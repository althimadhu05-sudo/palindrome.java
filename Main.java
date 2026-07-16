import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num=sc.nextInt();
        int org = num;
        int rev = 0;
        while(num>0)
        {
            int reminder = num%10;
            rev =rev*10+reminder;
            num=num/10;
        }
        if(org==rev)
        {
            System.out.println("it is palindrome");
        }
        else
        {
             System.out.println("it is not palindrome");
        }
    }    
}    