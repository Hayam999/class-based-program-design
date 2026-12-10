
// Represents the empty List of Accounts
public class MtLoA implements ILoA {

    MtLoA() {
    }

    public int deposit(int funds, int accNum) {
        throw new RuntimeException("Can't deposite funds to an empty list of accounts");
    }
}
