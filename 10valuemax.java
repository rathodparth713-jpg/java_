import java.util.*;

class max
{
    public static void main(String args[])
    {
        int a[]={10,20,30,40,50,60,70,80,90};

        int i,j,temp;

        for(i=0; i<9; i++)
        {
            for(j=i+1; j<9; j++)
            {
                if(a[i]>a[j])
                {
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }

        System.out.println("max1="+a[8]);
        System.out.println("max2="+a[7]);
        System.out.println("max3="+a[6]);
    }
}