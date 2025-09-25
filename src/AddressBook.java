import java.util.ArrayList;
import java.util.List;

public class AddressBook {
    private final List<BuddyInfo> buddies;

    public AddressBook() {
        this.buddies = new ArrayList<>();
    }

    public void addBuddy(BuddyInfo buddy) {
        if (buddy != null) {
            buddies.add(buddy);
        }
    }

    public void removeBuddy(BuddyInfo buddy) {
        buddies.remove(buddy);
    }

    public void MyBranch() {
    }

    public static void main(String[] args) {
        System.out.println("Address book");

        AddressBook addressBook = new AddressBook();
        BuddyInfo homer = new BuddyInfo("Homer", "742 Evergreen Terrace", "555-1234");

        addressBook.addBuddy(homer);
        addressBook.removeBuddy(homer);


    }
}
