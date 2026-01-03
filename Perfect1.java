import java.util.Scanner;
public class Perfect1{
    public static void main(String[] args)
    {
      int n,sum=0,i=1;
      Scanner sc=new Scanner(System.in);
      System.out.println("enter no:");
      n=sc.nextInt();
     
     while(i<=n/2)
     {
       if(n%i==0)
       {
          sum=sum+i;
       }
      }
      if(sum==n)
        System.out.println("perfect nuumber");
      else
        System.out.println("Not perfect number");
     }
}