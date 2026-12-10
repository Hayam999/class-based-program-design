import tester.*;

// Bank Account Examples and Tests
public class Examples {

    public Examples() {
        reset();
    }

    Account check1;
    Account savings1;
    Account credit1;
    Account check2;
    Account savings2;
    Account credit2;
    Account check3;
    Account savings3;
    Account credit3;

    // Initializes accounts to use for testing with effects.
    // We place inside reset() so we can "reuse" the accounts
    public void reset() {

        // Initialize the account examples
        check1 = new Checking(1, 100, "First Checking Account", 20);
        savings1 = new Savings(4, 200, "First Savings Account", 2.5);
        credit1 = new Credit(23, 500, "First credit account", 2000, 0.2);

        check2 = new Checking(45, 900, "Second Checking Account", 90);
        savings2 = new Savings(7, 300, "Second Savings Account", 1.25);
        credit2 = new Credit(8, 700, "Second Credit Account", 1500, 2.5);

        check3 = new Checking(5, 250, "Third Checking Account", 60);
        savings3 = new Savings(34, 3000, "Third Savings Account", 5.0);
        credit3 = new Credit(12, 600, "Third Credit Account", 10000, 4.5);

    }

    // Tests the exceptions we expect to be thrown when
    // performing an "illegal" action.
    // public void testExceptions(Tester t) {
    // reset();
    // t.checkException("Test for invalid Checking withdraw",
    // new RuntimeException("1000 is not available"),
    // this.check1,
    // "withdraw",
    // 1000);
    // }

    public void testWithdrawException(Tester t) {
        reset();
        t.checkException("Test for invalid Checking withdraw",
                new RuntimeException("The withdrawal transaction exceeds the permitted limit"),
                this.check3,
                "withdraw",
                500);
    }

    // Test the deposit method(s)
    public void testDeposit(Tester t) {
        reset();
        t.checkExpect(check1.withdraw(25), 75);
        t.checkExpect(check1, new Checking(1, 75, "First Checking Account", 20));
        reset();
    }

    public void testWithdraw(Tester t) {
        reset();
        t.checkExpect(check3.withdraw(40), 210);
        t.checkExpect(savings2.withdraw(300), 0);
        t.checkExpect(credit1.withdraw(1000), 1500);
    }

    public static void main(String[] args) {
        // ============================================================
        // DEBUG MODE: use this when you want to set a breakpoint and
        // step through a specific method. Tester.runReport is NOT used
        // here, so there's no 60ms watchdog timeout to fight with the
        // debugger -- you can pause for as long as you want.
        //
        // To use it: comment out the "NORMAL MODE" line below, uncomment
        // this block, edit the method call to whatever you're currently
        // debugging, put your breakpoint inside that method, then hit
        // Debug (F5) on this file/config.
        // ------------------------------------------------------------
        Examples ex = new Examples();
        int result = ex.credit1.withdraw(1000);
        // System.out.println(result);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new Examples(), false, false);
    }
}
