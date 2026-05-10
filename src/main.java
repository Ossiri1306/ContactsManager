class Contact {
    String name;
    String phoneNumber;
    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}

class ContactsManager {
    Contact[] myFriends = new Contact[500];
    int friendsCount = 0;

    public void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++;
    }

    public Contact searchContact(String searchName) {
        for (int i = 0; i < friendsCount; i++) {
            if (myFriends[i].name.equals(searchName)) return myFriends[i];
        }
        return null;
    }
}

public class main {
    public static void main(String[] args) {
        ContactsManager myContactsManager = new ContactsManager();
        myContactsManager.addContact(new Contact("Onyx", "0102030405"));
        myContactsManager.addContact(new Contact("Jean", "0708091011"));

        Contact res = myContactsManager.searchContact("Onyx");
        if (res != null) System.out.println("Numéro trouvé : " + res.phoneNumber);
    }
}