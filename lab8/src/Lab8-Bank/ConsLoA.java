
// Represents a non-empty List of Accounts...

abstract class AListBank implements ILoA {
    ILoA rest;

    AListBank(ILoA rest) {
        this.rest = rest;
    }

}

public class ConsLoA extends AListBank {
    Account first;

    public ConsLoA(Account first, ILoA rest) {
        this.first = first;
        super(rest);
    }

    public int deposit(int funds, int accNum) {
        if (this.first.accountNum == accNum) {
            return this.first.deposit(funds);

        } else {
            return this.rest.deposit(funds, accNum);
        }
    }

    public int withdraw(int funds, int accNum) {
        if (this.first.accountNum == accNum) {
            return this.first.withdraw(funds);
        } else {
            return this.rest.withdraw(funds, accNum);
        }

    }

    public void removeAccount(int accNum) {
        this.rest.removeAccountHelper(accNum, this);
    }

    public void removeAccountHelper(int accNum, AListBank prev) {
        if (this.first.accountNum == accNum) {
            prev.rest = this.rest;
        }

        else {
            this.rest.removeAccountHelper(accNum, this);
        }

    }

    /*
     * Template
     * Fields:
     * ... this.first ... --- Account
     * ... this.rest ... --- ILoA
     *
     * Methods:
     *
     * Methods for Fields:
     *
     */
}