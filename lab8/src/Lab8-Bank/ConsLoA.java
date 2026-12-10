
// Represents a non-empty List of Accounts...
public class ConsLoA implements ILoA {

    Account first;
    ILoA rest;

    public ConsLoA(Account first, ILoA rest) {
        this.first = first;
        this.rest = rest;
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