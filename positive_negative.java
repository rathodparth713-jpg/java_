import java.util.*;

public class positive_negative{
	public static void main(String[]args)
	{
		Scanner sc=new
		Scanner(System.in);
		System.out.println("enter a num:");
		int n=sc.nextInt();
		if(n>0)
			System.out.println("num is positive");
		else if(n<0)
			System.out.println("num is negative");
		else
			System.out.println("num is zero");
	}
}

		