import java.util.Scanner;
public class Loop6{
     public static void main(String[] args)
     {
       int x,y;
       Scanner sc=new Scanner(System.in);
       System.out.println("enter x and y:");
       x=sc.nextInt();
       y=sc.nextInt();
       for(int i=x;i<=y;i++)
       {
          System.out.println(i);
       }
     }
}