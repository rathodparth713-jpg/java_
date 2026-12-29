import java.util.Scanner;
class currency
{
	public static void main(String args[])
	{
		Scanner sc=new
		Scanner(System.in);
		double dollar,ruppes;
		double rate=85;
		
		System.out.print("enter dollar");
		dollar=sc.nextDouble();
		ruppes=dollar*rate;
		System.out.println("indian ruppes="+ruppes);
	}
}