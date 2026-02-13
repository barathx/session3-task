import java.util.Scanner;
class SwitchCase{
    public static void ReturnDay(int day)
    {
        switch(day)
        {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tueday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday"); 
                break;
            case 7:
                System.out.println("Sunday");
                break;
        }
    }
    public static void main(String[] args)
    {
        int day;
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the number between 1-7 :");
        day = rb.nextInt();
        ReturnDay(day);
    }
}