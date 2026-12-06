// represents a list of Person's buddies
class ConsLoBuddy implements ILoBuddy {

    Person first;
    ILoBuddy rest;

    ConsLoBuddy(Person first, ILoBuddy rest) {
        this.first = first;
        this.rest = rest;
    }

    public boolean present(Person that) {

        return this.first.same(that) || this.rest.present(that);

    }

    public int countCommonBuddies(int acc, Person that) {
        if (that.hasDirectBuddy(this.first)) {
            return this.rest.countCommonBuddies(acc + 1, that);
        } else {
            return this.rest.countCommonBuddies(acc, that);
        }
    }

    public boolean hasExtendedBuddy(Person that) {
        if (this.first.same(that)) {
            return true;
        } else if (this.first.hasDirectBuddy(that)) {
            return true;
        } else {
            return this.rest.hasExtendedBuddy(that);
        }
    }

    public int partyCount(int acc) {
        return this.rest.partyCount(this.first.countDirectBuddies() + 1);
    }

    public int countDirectBuddies() {
        return 1 + this.rest.countDirectBuddies();
    }
}
