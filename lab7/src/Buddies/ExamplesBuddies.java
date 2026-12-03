import tester.*;

// runs tests for the buddies problem
public class ExamplesBuddies {

    public void initBuddies() {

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

        ann.addBuddy(bob);
        ann.addBuddy(cole);

        bob.addBuddy(ann);
        bob.addBuddy(ed);
        bob.addBuddy(hank);

        cole.addBuddy(dan);

        dan.addBuddy(cole);

        ed.addBuddy(fay);

        fay.addBuddy(ed);
        fay.addBuddy(gabi);

        gabi.addBuddy(ed);
        gabi.addBuddy(fay);

        jan.addBuddy(kim);
        jan.addBuddy(len);

        kim.addBuddy(jan);
        kim.addBuddy(len);

        len.addBuddy(jan);
        len.addBuddy(kim);

    }

}