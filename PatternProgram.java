import java.util.Scanner;
public class PatternProgram{
    public static void Returnpattern(int num)
    {
        for(int i = 1; i <=  num ; i++ )
        {
            for(int j = 0;j < i; j++)
            {
                System.out.print(" "+" * "+ " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int num;
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the num :");
        num = rb.nextInt();
        Returnpattern(num);
    }
}
