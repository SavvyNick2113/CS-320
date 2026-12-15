/*
 * ContactService.java
 * CS 320 Project One
 * Author: Nicholas Akers
 *
 * Adds, deletes, and updates contacts. Contacts are stored in memory in a
 * HashMap. The key is the contact ID, which makes it quick to find a
 * contact and easy to block duplicate IDs.
 */
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    // Key = contact ID, value = the Contact object
    private final Map<String, Contact> contacts = new HashMap<>();

    // Adds a contact. Throws if the contact is null or if another contact
    // already uses the same ID.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Deletes the contact with the given ID. remove() returns null when
    // nothing was stored under that ID, so that case throws.
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
    }

    // ---------- Updates ----------
    // Each method finds the contact by ID, then calls the matching setter.
    // The setter checks the new value, so updates follow the same rules
    // as creating a contact.

    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    // Returns the contact with the given ID, or null if there is none.
    // Used by the tests to check that adds, deletes, and updates worked.
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Finds a contact for the update methods. Throws if the ID is not found.
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        return contact;
    }
}
