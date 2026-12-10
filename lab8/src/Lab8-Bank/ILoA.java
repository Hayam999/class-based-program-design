
// Represents a List of Accounts
public interface ILoA {

    int deposit(int funds, int accNum);

    int withdraw(int funds, int accNum);

    void removeAccount(int accNum);

    void removeAccountHelper(int accNum, AListBank prev);

}
