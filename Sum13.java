import java.util.Scanner;
public class Sum13{
    public static void main(String[] args)
    {
      int sum=0,n;
      Scanner sc=new Scanner(System.in);
      System.out.println("enter n:");
      n=sc.nextInt();

      sum=n*(n+1)/2;

      System.out.println("sum of first "+n+" numbers="+sum);
    }
}