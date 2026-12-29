import java.util.*;
class room_constructor
{
    double length, breadth, area;

    room_constructor(double l, double b)
    {
        length = l;
        breadth = b;
        area = length * breadth;
    }

    void display()
    {
        System.out.println("Room Details:");
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Area = " + area);
    }

    public static void main(String args[])
    {
        room_constructor r = new room_constructor(10, 5);

        r.display();
    }
}