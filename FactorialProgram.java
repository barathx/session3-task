import java.util.Scanner;
class FactorialProgram{
    public static void ReturnFactorial(int num)
    {
        int i;
        int fact = 1;
        for (i = 1;i <= num ;i++)
        {
            fact=fact*i;
        }
        System.out.println("Factorial of "+ num + " is "+fact);
    }
    public static void main(String[] args)
    {
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = rb.nextInt();
        ReturnFactorial(num);
    }
}