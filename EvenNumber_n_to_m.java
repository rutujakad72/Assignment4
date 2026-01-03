import java.util.Scanner;
public class EvenNumber_n_to_m
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two number:");
		int n=sc.nextInt();
		int m=sc.nextInt();
		for(int i=n;i<=m;i++)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
			
		}
		
	}
}
