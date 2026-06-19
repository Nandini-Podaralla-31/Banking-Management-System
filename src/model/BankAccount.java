package model;

public class BankAccount {
   private int accountNumber;
   private String accountHolderName;
   private  String accountType;
   private double balance;
   public BankAccount( int accountNumber, String accountHolderName,String accountType, double balance){
       this.accountNumber=accountNumber;
       this.accountHolderName=accountHolderName;
       this.accountType=accountType;
       this.balance=balance;
   }
   public int getAccountNumber(){
       return accountNumber;
   }

   public void setAccountHolderName(String accountHolderName)
    {
        this.accountHolderName=accountHolderName;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }


    public void setAccountType(String accountType)
    {
        this.accountType=accountType;
    }
    public String getAccountType(){
        return accountType;
    }

   public void deposit(double amount)
   {
       balance=balance+amount;
   }
    public double getBalance(){
        return balance;
    }

    public void withdraw(double amount){
       balance=balance-amount;
    }
    @Override
    public String toString() {
        return "--------------------------------\n" +
                "Account Number : " + accountNumber + "\n" +
                "Holder Name    : " + accountHolderName + "\n" +
                "Account Type   : " + accountType + "\n" +
                "Balance        : " + balance + "\n" +
                "--------------------------------";
    }
}
