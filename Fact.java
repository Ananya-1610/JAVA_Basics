import java.util.Scanner;
class Fact{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int fact = 1;
        System.out.print("Enter any integer : ");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++)
        {
            fact = fact * i;
        }
        System.out.println(n+"! = "+fact);
    }
}
