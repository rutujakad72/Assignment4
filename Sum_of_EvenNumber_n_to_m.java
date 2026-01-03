import java.util.Scanner;
public class Sum_of_EvenNumber_n_to_m{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number:");
		int n=sc.nextInt();
		int m=sc.nextInt();
		int sum=0;
		for(int i=n;i<=m;i++)
		{
			if(i%2==0)
			{
				sum +=i;
			}
			
		}
  		System.out.println("Sum="+sum);
	}
}
