import java.util.Scanner;
public class Sum12{
   public static void main(String[] args)
   {
     int n, sum=0;
     Scanner sc=new Scanner(System.in);
     System.out.println("enter n:");
     n=sc.nextInt();
     for(int i=1;i<=n;i++)
     {
       sum=sum+i;
      }
     System.out.println("sum:"+sum);
   }
}