import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== SMART BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Account Type (Savings): ");
                    String type = sc.nextLine();

                    System.out.print("Enter Initial Deposit: ");
                    double deposit = sc.nextDouble();

                    BankAccount acc = new SavingsAccount(name, type, deposit);
                    accounts.add(acc);

                    System.out.println("Account created successfully!");
                    System.out.println("Account Number: " + acc.getAccountNumber());

                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNum = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double dep = sc.nextDouble();

                    for(BankAccount a : accounts) {
                        if(a.getAccountNumber() == accNum) {
                            a.deposit(dep);
                        }
                    }

                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int wAcc = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double wAmt = sc.nextDouble();

                    for(BankAccount a : accounts) {
                        if(a.getAccountNumber() == wAcc) {
                            try {
                                a.withdraw(wAmt);
                            } catch(InsufficientBalanceException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }

                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int vAcc = sc.nextInt();

                    for(BankAccount a : accounts) {
                        if(a.getAccountNumber() == vAcc) {
                            a.displayAccountDetails();
                        }
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using Smart Banking System!");

                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 5);

        sc.close();
    }
}