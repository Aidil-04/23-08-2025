public class SavingsAccount3 {
    

    int balance1 = 1000;
    String name1 = "Ahmed";

    int balance2 = 2000;
    String name2 = "Aidil";
//Model Rekening "10"

    public double balance;
    public double interestRate = 0.01;
    public String name;

    public void displayCustomer(){
    System.out.println("Customer: "+ name);
    System.out.println("Balance: " + balance);
    System.out.println("Rate: " + interestRate);

}//end method displayCustomer

    public void deposit(int x){
    balance += x;

}//end method deposit "19"

public double calcInterest(){
double interest = balance*interestRate/12;
return interest;

}//end method calcInterest "22-23"

public void withdraw(int x){
    if (x < 0) {
 System.out.println("Withdrawal can't be negative");
    } else if (x > balance) {
        System.out.println("Balance is not enough");
    } else {
        balance -= x;
        System.out.println( x  + " Is Withdrawn. New Balance is "+ balance);
    }

}//end class SavingsAccount
}