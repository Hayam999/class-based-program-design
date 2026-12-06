
// represents a Person with a user name and a list of buddies
class Person {

    String username;
    ILoBuddy buddies;

    Person(String username) {
        this.username = username;
        this.buddies = new MTLoBuddy();
    }

    public boolean same(Person that) {
        return this.username.equals(that.username);
    }

    // returns true if this Person has that as a direct buddy
    boolean hasDirectBuddy(Person that) {
        return this.buddies.present(that);
    }

    // returns the number of people who will show up at the party
    // given by this person
    int partyCount() {
        return this.buddies.partyCount(0);
    }

    // returns the number of people that are direct buddies
    // of both this and that person
    int countCommonBuddies(Person that) {
        return this.buddies.countCommonBuddies(0, that);
    }

    // will the given person be invited to a party
    // organized by this person?
    boolean hasExtendedBuddy(Person that) {
        return this.buddies.hasExtendedBuddy(that);
    }

    // EFFECT:
    // Change this person's buddy list so that it includes the given person
    void addBuddy(Person buddy) {
        this.buddies = new ConsLoBuddy(buddy, this.buddies);
    }

    int countDirectBuddies() {
        return this.buddies.countDirectBuddies();
    }

}
