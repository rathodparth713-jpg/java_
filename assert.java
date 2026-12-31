import java.util.*;

class assertt
{
	public static void main(String[]args)
	{
		int age=35;
		assert age>=18:"age must be 18 or above to vote";
		System.out.println("yes");//java -ea assert
	}
}