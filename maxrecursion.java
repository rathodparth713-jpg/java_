import java.util.*;
public class maxrecursion{
   static int max(int a[],int n)
   {
	   if(n==1)
		   return a[0];
	   return Math.max(a[n-1], max(a, n-1));
   }   
public static void main(String []args)
{
	int a[]={12,45,7,100,101,56};
	System.out.println("maximum element="+ max(a,a.length));
}
   }
