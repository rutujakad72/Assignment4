import java.util.Scanner;
public class Palindrome{
    public static void main(String args[])
    {
       int rev=0,n;
       
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number:");
        n=sc.nextInt();
        int temp=n;
        while(n>0)
        {
           int rem=n%10;
           rev=rev*10+rem;
           n=n/10;
         }
       if(rev==temp)
            System.out.println("palindrome number");
       else  
            System.out.println("not palindrome number");
    }
}
