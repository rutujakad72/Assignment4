import java.util.Scanner;
public class PrimeCheck{
  public static void main(String[] args)
  {
    int n,i,count=0;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number");
    n=sc.nextInt();
    

    for(i=2;i<=n;i++)
    {  
       if(n%i==0)
       {
          count++;
       }
     }
     if(count==1)
        System.out.println("number is prime:"+n);
     else
        System.out.println("number is not prime:"+n);
    }
}