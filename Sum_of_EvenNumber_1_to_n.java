import java.util.Scanner;
public class Sum_of_EvenNumber_100_to_n{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n:");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
				sum +=i;
			}
			
		}
  		System.out.println("Sum="+sum);
	}
}
