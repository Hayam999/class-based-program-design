
// represents an empty list of Person's buddies
class MTLoBuddy implements ILoBuddy {
    MTLoBuddy() {
    }

    public boolean present(Person that) {
        return false;
    }

    public int countCommonBuddies(int acc, Person that) {
        return acc;
    }

    public boolean hasExtendedBuddy(Person that) {
        return false;
    }

    public int partyCount(int acc) {
        return acc;
    }

    public int countDirectBuddies() {
        return 0;
    }

}
