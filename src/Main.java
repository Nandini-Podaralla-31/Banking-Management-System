import model.BankAccount;
import service.BankService;
import java.sql.Connection;
import Database.DBConnection;

import java.util.*;
public class Main {

    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Connected Successfully!");
        } else {
            System.out.println("Connection Failed!");
        }


        Scanner sc = new Scanner(System.in);
        int choice=0;
        BankService bankService = new BankService();

        do {
            System.out.println("-----Welcome to Banking Management System!-------");
            System.out.println("Select Your choice:");
            System.out.println("1.Add an account\n2.view all accounts\n3.deposit\n4.withdraw\n5.Search an Account\n6.Delete an account\n7.Transfer money\n8.exit");
            try {
                choice = sc.nextInt();


                switch (choice) {

                    case 1:
                        try {
                            System.out.println("Enter Account Number:");
                            int accNum = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Account Holder Name: ");
                            String accHolderName = sc.nextLine();

                            System.out.print("Enter Account Type: ");
                            String accType = sc.nextLine();

                            System.out.print("Enter Initial Balance: ");
                            int bal = sc.nextInt();

                            BankAccount account = new BankAccount(accNum, accHolderName, accType, bal);
                            if (bankService.addAccount(account)) {
                                System.out.println("Account added successfully!");
                            } else {
                                System.out.println("Failed to add account.");
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;
                    case 2:
                        bankService.displayAllAccounts();
                        break;
                    case 3:
                        try {
                            System.out.println("Enter account number:");
                            int accountNumber = sc.nextInt();
                            System.out.println("Enter deposit amount:");
                            double amount = sc.nextDouble();

                            if (bankService.deposit(accountNumber, amount)) {
                                BankAccount acc = bankService.searchAccount(accountNumber);
                                System.out.println("Deposit successful!");
                                System.out.println("Current Balance: " + acc.getBalance());
                                System.out.println("--------------------------------------");
                            } else {
                                System.out.println("No accounts or Invalid amount");
                                System.out.println("--------------------------------------");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;
                    case 4:
                        try {
                            System.out.println("Enter account number:");
                            int accnum = sc.nextInt();
                            System.out.println("Enter amount:");
                            double amt = sc.nextDouble();
                            if (bankService.withdraw(accnum, amt)) {
                                BankAccount acc = bankService.searchAccount(accnum);
                                System.out.println("withdraw successful! collect your money");
                                System.out.println("Your available balance is:" + acc.getBalance());
                                System.out.println("--------------------------------------");
                            } else {
                                System.out.println("No accounts or Invalid amount");
                                System.out.println("--------------------------------------");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;

                    case 5:
                        try {
                            System.out.println("Enter Account number:");
                            BankAccount acc = bankService.searchAccount(sc.nextInt());
                            if (acc != null) {
                                System.out.println(acc);
                            } else {
                                System.out.println("Account not found!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;

                    case 6:
                        try {
                            System.out.println("Enter the account number:");
                            if (bankService.deleteAccount(sc.nextInt())) {
                                System.out.println("Account deleted successfully...!");
                                System.out.println("--------------------------------");

                            } else {
                                System.out.println("No  account exists with that account number");
                                System.out.println("--------------------------------");

                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;
                    case 7:
                        try {
                            System.out.println("Enter sender's account number:");
                            int senderAccNum = sc.nextInt();
                            System.out.println("Enter receiver's account number:");
                            int receiverAccNum = sc.nextInt();

                            System.out.println("Enter Amount:");
                            double amu = sc.nextDouble();

                            if (bankService.transferMoney(senderAccNum, receiverAccNum, amu)) {
                                System.out.println("Transaction Successful...!");
                                System.out.println("--------------------------------");
                            } else {
                                System.out.println("Transaction failed.Please check account number and try again");
                                System.out.println("--------------------------------");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid Input. Please Enter required input");
                            sc.nextLine();
                        }
                        break;
                    case 8:
                        System.out.println("Thank you..Exiting....");
                        break;
                    default:
                        System.out.println("Enter a valid Number!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please Enter required input");
                sc.nextLine();
            }
        }while (choice != 8) ;
    }
}