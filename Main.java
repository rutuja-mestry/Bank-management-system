
package p1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Account Balance");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                System.out.println("\nSelect Account Type:");
                System.out.println("1. Saving Account");
                System.out.println("2. Current Account");
                System.out.println("3. Salary Account");
                System.out.println("4. Loan Account");

                System.out.print("Enter account type: ");
                int type = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Account Number: ");
                int accNo = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Holder Name: ");
                String name = sc.nextLine();

                System.out.print("Enter IFSC Code: ");
                String ifsc = sc.nextLine();

                System.out.print("Enter Address: ");
                String address = sc.nextLine();

                Account account = null;

                switch (type) {

                case 1:
                    System.out.print("Enter Initial Balance: ");
                    double savingBalance =
                            Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Interest Rate: ");
                    double rate =
                            Double.parseDouble(sc.nextLine());

                    account = new SavingAccount(
                            accNo, name, savingBalance,
                            ifsc, address, rate);
                    break;

                case 2:
                    System.out.print("Enter Initial Balance: ");
                    double currentBalance =
                            Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Overdraft Limit: ");
                    double overdraft =
                            Double.parseDouble(sc.nextLine());

                    account = new CurrentAccount(
                            accNo, name, currentBalance,
                            ifsc, address, overdraft);
                    break;

                case 3:
                    System.out.print("Enter Initial Balance: ");
                    double salaryBalance =
                            Double.parseDouble(sc.nextLine());

                    account = new SalaryAccount(
                            accNo, name, salaryBalance,
                            ifsc, address);
                    break;

                case 4:
                    System.out.print("Enter Loan Amount: ");
                    double loanAmount =
                            Double.parseDouble(sc.nextLine());

                    account = new LoanAccount(
                            accNo, name, 0,
                            ifsc, address, loanAmount);
                    break;

                default:
                    System.out.println("Invalid Account Type!");
                }

                if (account != null) {
                    accounts.add(account);
                    System.out.println("Account created successfully!");
                    System.out.println(account);
                }
                break;

            case 2:
                if (accounts.isEmpty()) {
                    System.out.println("No accounts available.");
                } else {
                    for (Account a : accounts) {
                        System.out.println(a);
                    }
                }
                break;

            case 3:
                System.out.print("Enter Account Number: ");
                int depositNo = Integer.parseInt(sc.nextLine());

                Account depositAccount = findAccount(accounts, depositNo);

                if (depositAccount != null) {
                    if (depositAccount instanceof LoanAccount) {
                        System.out.println("Use loan repayment option in the code to repay this loan.");
                    } else {
                        System.out.print("Enter Deposit Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());
                        depositAccount.deposit(amount);

                        System.out.println(
                                new Transaction(depositNo, "Deposit", amount));
                    }
                } else {
                    System.out.println("Account not found!");
                }
                break;

            case 4:
                System.out.print("Enter Account Number: ");
                int withdrawNo = Integer.parseInt(sc.nextLine());

                Account withdrawAccount = findAccount(accounts, withdrawNo);

                if (withdrawAccount != null) {
                    System.out.print("Enter Withdrawal Amount: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    withdrawAccount.withdraw(amount);

                    System.out.println(
                            new Transaction(withdrawNo, "Withdrawal", amount));
                } else {
                    System.out.println("Account not found!");
                }
                break;

            case 5:
                System.out.print("Enter Account Number: ");
                int searchNo = Integer.parseInt(sc.nextLine());

                Account found = findAccount(accounts, searchNo);

                if (found != null) {
                    System.out.println("Account Holder: " + found.getHolderName());
                    System.out.println("Balance: " + found.getBalance());
                } else {
                    System.out.println("Account not found!");
                }
                break;

            case 6:
                System.out.println("Thank you for using Bank Management System!");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    public static Account findAccount(
            ArrayList<Account> accounts, int accNo) {

        for (Account a : accounts) {
            if (a.getAccNo() == accNo) {
                return a;
            }
        }

        return null;
    }
}
