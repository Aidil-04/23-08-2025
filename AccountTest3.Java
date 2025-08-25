public class AccountTest3{

    public static void main(String[] args){
    SavingsAccount3 sa0001 = new SavingsAccount3();
    sa0001.balance = 1000;
    sa0001.balance += sa0001.calcInterest();
    sa0001.name = "Ahmed";
    sa0001.deposit(1000);
    sa0001.interestRate = 0.02;
    sa0001.withdraw(500);


    SavingsAccount3 sa0002 = new SavingsAccount3();
    sa0002.balance = 2000;
    sa0002.balance += sa0002.calcInterest();
    sa0002.name = "Aidil";
    sa0002.deposit(2000);
    sa0002.interestRate = 0.02;
    sa0002.withdraw(5000);

}//end method main
}//end class AccountTest