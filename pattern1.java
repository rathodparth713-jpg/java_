import java.util.*;

class pattern{
	public static void main(String args[])
	{
		int i,j;
		for(i=1;i<=5;i++)
		{
			int n=(i==5) ? 4:i;
			for(j=i;j<=n;j++)
			{
				System.out.println(j);
			}
		}
	}
}
