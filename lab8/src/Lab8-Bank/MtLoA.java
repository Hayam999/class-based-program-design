
// Represents the empty List of Accounts
public class MtLoA implements ILoA {

    MtLoA() {
    }

    public int deposit(int funds, int accNum) {
        throw new RuntimeException("No such account");
    }

    public int withdraw(int funds, int accNum) {
        throw new RuntimeException("No such account");
    }

    public void removeAccount(int accNum) {
        throw new RuntimeException("No such account");
    }

    public void removeAccountHelper(int accNum, ILoA prev) {
        throw new RuntimeException("No such account");
    }

    public void removeAccountHelper(int accNum, AListBank prev) {
        throw new RuntimeException("No such account");
    }
}
