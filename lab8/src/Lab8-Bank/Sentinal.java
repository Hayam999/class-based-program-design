
public class Sentinal extends AListBank {

    Sentinal(ILoA rest) {
        super(rest);
    }

    public int deposit(int funds, int accNum) {
        return this.rest.deposit(funds, accNum);
    }

    public int withdraw(int funds, int accNum) {
        return this.rest.withdraw(funds, accNum);
    }

    public void removeAccount(int accNum) {
        this.rest.removeAccountHelper(accNum, this);
    }

    public void removeAccountHelper(int accNum, AListBank prev) {
        return;
    }
}