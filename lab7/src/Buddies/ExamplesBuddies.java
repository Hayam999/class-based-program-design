import tester.*;

// runs tests for the buddies problem
public class ExamplesBuddies {

    Person ann = new Person("Ann");
    Person bob = new Person("Bob");
    Person cole = new Person("Cole");
    Person dan = new Person("Dan");
    Person ed = new Person("Ed");
    Person fay = new Person("Fay");
    Person gabi = new Person("Gabi");
    Person hank = new Person("Hank");
    Person jan = new Person("Jan");
    Person kim = new Person("Kim");
    Person len = new Person("Len");

    void initBuddies() {
        this.ann.addBuddy(bob);
        this.ann.addBuddy(cole);

        this.bob.addBuddy(ed);
        this.bob.addBuddy(hank);
        this.bob.addBuddy(ann);

        this.cole.addBuddy(dan);

        this.dan.addBuddy(cole);

        this.ed.addBuddy(fay);

        this.fay.addBuddy(ed);
        this.fay.addBuddy(gabi);

        this.gabi.addBuddy(ed);
        this.gabi.addBuddy(fay);

        this.jan.addBuddy(kim);
        this.jan.addBuddy(len);

        this.kim.addBuddy(jan);
        this.kim.addBuddy(len);

        this.len.addBuddy(jan);
        this.len.addBuddy(kim);
    }

    void testSame(Tester t) {
        t.checkExpect(this.ed.same(this.ed), true);
        t.checkExpect(this.len.same(this.ed), false);
    }

    void testHasDirectBuddy(Tester t) {
        initBuddies();
        t.checkExpect(this.ann.hasDirectBuddy(jan), false);
        t.checkExpect(this.fay.hasDirectBuddy(gabi), true);
        t.checkExpect(this.ann.hasDirectBuddy(this.bob), true);
    }

    void testCountCommonBuddies(Tester t) {
        initBuddies();
        t.checkExpect(this.bob.countCommonBuddies(this.ann), 0);
        t.checkExpect(this.kim.countCommonBuddies(this.len), 3);
    }

    void testHasExtendedBuddies(Tester t) {
        initBuddies();
        t.checkExpect(this.bob.hasExtendedBuddy(cole), true);
        t.checkExpect(this.fay.hasExtendedBuddy(ann), false);
    }

    void testPartyCount(Tester t) {
        initBuddies();
        t.checkExpect(this.ann.partyCount(), 6);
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

        ExamplesBuddies b = new ExamplesBuddies();
        b.initBuddies();
        boolean result = b.bob.hasExtendedBuddy(b.cole);
        System.out.println(result);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExamplesBuddies(), false, false);
    }

}