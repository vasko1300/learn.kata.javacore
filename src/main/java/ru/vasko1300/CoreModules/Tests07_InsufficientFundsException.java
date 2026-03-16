package ru.vasko1300.CoreModules;

public class Tests07_InsufficientFundsException {
    public static void main(String[] args) {
        Checking c = new Checking(101);
        c.deposit(400);
        try {
            c.withdraw(100);
            c.withdraw(500);
        } catch (InsufficentFundsException e) {
            System.out.println("Недостаточно средств. Текущий баланс: " + c.getBalance() +
                    " Попытка снятия " + e.getAmount());
            e.printStackTrace();
        }
    }
}

class Checking {
    private int account;
    private double balance;
    Checking(int account) {
        this.account = account;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println("Депозит: " + amount + " Текущий баланс: " + balance);;
    }
    void withdraw(double amount) throws InsufficentFundsException {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Снятие: " + amount + " Текущий баланс: " + balance);;
        } else {
            double needs = amount - balance;
            throw new InsufficentFundsException(needs);
        }
    }
    int getAccount() {
        return account;
    }
    double getBalance(){
        return balance;
    }
}

class InsufficentFundsException extends Exception {
    private double amount;
    InsufficentFundsException(double amount) {
        this.amount = amount;
    }
    double getAmount() {
        return amount;
    }
}