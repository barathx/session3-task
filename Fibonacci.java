import java.util.Scanner;
class Fibonacci{

        public static void PrintFibonacci(int n)
        {
            int f0 = 0;
            int f1 = 1;
            int i = 0;
            int fn;
            do {
                System.out.print(" " + f0 + " ");
                fn = f0 + f1;
                f0 = f1;
                f1 = fn;
                i++;
            }
            while (i < n);
        }

        public static void main(String[] args){
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the number you want to print fibonacci :");
        int n = rb.nextInt();
        PrintFibonacci(n);
    }
}