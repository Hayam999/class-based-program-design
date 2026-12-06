
// represents a list of Person's buddies
interface ILoBuddy {
    boolean present(Person that);

    int countCommonBuddies(int acc, Person that);

    boolean hasExtendedBuddy(Person that);

    int partyCount(int acc);

    int countDirectBuddies();
}
