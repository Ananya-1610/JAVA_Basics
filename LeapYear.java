import java.util.Scanner;
class LeapYear{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year that you want to check : ");
        int year = sc.nextInt();

        if(year % 4 == 0)
        {
            System.out.println(year+" is a leap year.");
        }
        else
        {
            System.out.println(year+" is not a leap year.");
        }
    }
}