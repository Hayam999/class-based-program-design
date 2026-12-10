
// Represents a Bank with list of accounts
public class Bank {

    String name;
    ILoA accounts;

    public Bank(String name) {
        this.name = name;

        // Each bank starts with no accounts
        this.accounts = new MtLoA();
    }

    // EFFECT: Add a new account to this Bank
    void add(Account acct) {
        this.accounts = new ConsLoA(acct, this.accounts);
    }

    int deposit(int funds, int accNum) {
        return this.accounts.deposit(funds, accNum);
    }

    int withdraw(int funds, int accNum) {
        return this.accounts.withdraw(funds, accNum);
    }

    // EFFECT: Remove the given account from this Bank
    // i know that i should define removeAccountHelper(int accNum, ILoA prevRest);
    void removeAccount(int acctNum) {
        this.accounts.removeAccount(acctNum);
    }

}
