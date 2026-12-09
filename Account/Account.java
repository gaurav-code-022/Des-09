package Desember.array_09.account;
import java.util.Scanner;

public class Account {
    private String accountNumber;
    private double balance;
    private Scanner sc = new Scanner(System.in);

    public Account(){
        acceptInfo();
        System.out.println();
        showInfo();
    }
    public Account(String accountNumber,double balance){
        setAccountNumber(accountNumber);
        setBalance(balance);
//        System.out.println();
        System.out.println("Account Number : "+getAccountNumber());
        System.out.println("Balance : "+getBalance());
    }

    public void setAccountNumber(String accountNumber){
        if (accountNumber == null || accountNumber.trim().isEmpty()){
            System.out.println("Error! Account number Should not be Null and Empty..");
            return;
        }
        this.accountNumber=accountNumber;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public void setBalance(double balance){
        if(balance<0){
            System.out.println("Error! Balance Should not be negative..");
            return;
        }
        this.balance=balance;
    }
    public double getBalance(){
        return balance;
    }

    public void acceptInfo(){
        System.out.print("Enter Account Number : ");
        setAccountNumber(sc.next());
        System.out.print("Enter Balance (Positive NO.): ");
        setBalance(sc.nextDouble());
    }

    public void showInfo(){
        System.out.println("Account Number Is : "+getAccountNumber());
        System.out.println("Balance Is :"+getBalance());
    }

}
