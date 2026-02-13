import java.util.Scanner;
class ToFindLargestOfNum{
    public static void LargestOfnumbers(int a , int b , int c)
    {
        if (a > b && a > c)
        {
            System.out.println(a + " is largest ");
        }
        else if (b > a && b > c)
        {
            System.out.println(b + " is largest ");
        }
        else
        {
            System.out.println(c + " is largest ");
        }
    }
    public static void main(String[] args)
    {
        int a,b,c;
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter three numbers :");
        a = rb.nextInt();
        b = rb.nextInt();
        c = rb.nextInt();
        LargestOfnumbers(a,b,c);
    }
}