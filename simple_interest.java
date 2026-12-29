import java.util.Scanner;

class Interest
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        float p, r, t, si;

        System.out.print("Enter principal: ");
        p = sc.nextFloat();

        System.out.print("Enter rate: ");
        r = sc.nextFloat();

        System.out.print("Enter time: ");
        t = sc.nextFloat();

        si = (p * r * t);

        System.out.println("Simple Interest = " + si);

       
    }
}
