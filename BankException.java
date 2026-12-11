import java.lang.Exception;
class Bank {
    float balance;

    Bank(float balance) {
        this.balance = balance;
    }

    void withdraw(float amt) {
        try {
            if (balance < amt) {
                throw new Exception("Insufficient Balance!!");
            }
            balance = balance - amt;
            System.out.println(amt + " withdrawn.");
            System.out.println("Updated Balance = " + balance);
        }

        catch(Exception e) {
            System.out.println("Unsuccessful Withdrawal.");
            System.out.println(e.getMessage());
        }

        finally {
            System.out.println("Transaction Closed.");
        }
    }
}

class BankException {
    public static void main(String[] args) {

        Bank b1 = new Bank(4000f);
        b1.withdraw(1000f);

        System.out.println();

        Bank b2 = new Bank(1000f);
        b2.withdraw(4000f);
    }
}