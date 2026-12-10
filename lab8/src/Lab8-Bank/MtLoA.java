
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
}
