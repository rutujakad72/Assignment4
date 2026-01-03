import java.util.Scanner;
public class Sum_of_EvenNumber_100_to_200{
	public static void main(String[] args)
	{
		int sum=0;
		for(int i=100;i<=200;i++)
		{
			if(i%2==0)
			{
				sum +=i;
			}
			
		}
  		System.out.println("Sum="+sum);
	}
}
