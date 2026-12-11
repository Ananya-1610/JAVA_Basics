import java.util.Scanner;
class Neon{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any integer : ");
        int num = sc.nextInt();

        int sq = num * num;

        int sum = 0;

        while(sq>0)
        {
            int dig = sq % 10;
            sum = sum + dig;
            sq = sq /10;
        }
        if (sum == num){
            System.out.println(num+" is a neon number..");
        }
        else
            {System.out.println(num+" is not a neon number..");}
    }
}