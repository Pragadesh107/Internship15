import java.util.Scanner;
public class ATMinterface {
    public static void main(String[] args) 
    {
        Scanner s = new Scanner(System.in);
        double balance = 10000;
        while(true) 
        {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = s.nextInt();
            switch (choice) 
            {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    balance += s.nextDouble();
                    break;
                case 3:
                    System.out.print("Enter withdraw amount: ");
                    double withdraw = s.nextDouble();
                    if(withdraw <= balance)
                        balance -= withdraw;
                    else
                        System.out.println("Insufficient balance!");
                    break;
                case 4:
                    System.out.println("Thank you!");
                    s.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
