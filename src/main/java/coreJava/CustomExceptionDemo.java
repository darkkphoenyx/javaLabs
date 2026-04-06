package coreJava;

public class CustomExceptionDemo{ //this is called the runner class for obvious reasons
    public static void main(String[] args) {
        BankAccount yourAcc = new BankAccount(10000);

        try{
            yourAcc.withdraw(15000);
        }catch(InsufficientBalanceException e){
            System.out.println("Exception encountered: " + e.getMessage());
        }
    }
}