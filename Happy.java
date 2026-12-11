import java.util.Scanner;
class Happy{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any integer : ");
        int num = sc.nextInt();

        while(num!=1 && num!=4)
        {
            int sum = 0;
            while (num>0) 
            { 
                int dig = num % 10;
                sum = sum + dig*dig;
                num = num/10;
            }
            num = sum;
        }
        if (num == 1){
            System.out.println(" Happy number :)");
        }
        else
            {System.out.println("NOT a happy number :(");}
    }
}