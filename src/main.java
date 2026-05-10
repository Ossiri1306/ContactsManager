// C'est ici que je définis ce qu'est un "Contact" (Nom et Téléphone)
class Contact {
    String name;
    String phoneNumber;

    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}

// Cette classe sert à gérer ma liste d'amis
class ContactsManager {
    Contact[] myFriends = new Contact[500];
    int friendsCount = 0;

    // Cette fonction permet d'ajouter un nouvel ami dans le tableau
    public void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++; // J'augmente le compteur à chaque ajout
    }

    // Ici, je cherche un numéro en donnant le nom de la personne
    public Contact searchContact(String searchName) {
        // Je parcours tout mon tableau d'amis un par un
        for (int i = 0; i < friendsCount; i++) {
            // Si le nom correspond, je renvoie les infos de cet ami
            if (myFriends[i].name.equals(searchName)) {
                return myFriends[i];
            }
        }
        // Si la boucle finit sans rien trouver, je renvoie "null"
        return null;
    }
}

public class main {
    public static void main(String[] args) {
        // J'initialise mon gestionnaire de contacts
        ContactsManager myContactsManager = new ContactsManager();

        // J'ajoute mes contacts de test ici
        myContactsManager.addContact(new Contact("Onyx", "0102030405"));
        myContactsManager.addContact(new Contact("Jean", "0708091011"));

        // Je lance une recherche pour voir si mon code fonctionne
        String cible = "Onyx";
        Contact res = myContactsManager.searchContact(cible);

        if (res != null) {
            System.out.println("Le numéro de " + cible + " est : " + res.phoneNumber);
        } else {
            System.out.println("Désolé, ce contact n'existe pas.");
        }
    }
}