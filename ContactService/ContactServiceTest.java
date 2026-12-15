/*
 * ContactServiceTest.java
 * CS 320 Project One
 * Author: Nicholas Akers
 *
 * JUnit 5 tests for the ContactService class: adding contacts with unique
 * IDs, deleting contacts by ID, and updating each updatable field by ID.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    // Runs before every test. Each test starts with a new service that holds
    // one contact (ID "1001"), so tests do not affect each other.
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact("1001", "Nick", "Akers", "8165551234", "123 Main St");
        service.addContact(contact);
    }

    // ---------- Add contacts with a unique ID ----------

    @Test
    public void testAddContact() {
        // The service should return the same object that was added
        assertSame(contact, service.getContact("1001"));
    }

    @Test
    public void testAddMultipleContactsWithUniqueIds() {
        Contact second = new Contact("1002", "John", "Smith", "9135550000", "456 Oak Ave");
        service.addContact(second);
        assertSame(contact, service.getContact("1001"));
        assertSame(second, service.getContact("1002"));
    }

    @Test
    public void testAddDuplicateIdThrows() {
        // "1001" is already used by the contact from setUp()
        Contact duplicate = new Contact("1001", "Jane", "Doe", "8165559999", "789 Elm St");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        // The original contact should still be the one stored
        assertSame(contact, service.getContact("1001"));
    }

    @Test
    public void testAddNullContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---------- Delete contacts by contact ID ----------

    @Test
    public void testDeleteContact() {
        service.deleteContact("1001");
        assertNull(service.getContact("1001"));
    }

    @Test
    public void testDeleteMissingIdThrows() {
        // No contact has the ID "9999"
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("9999"));
    }

    @Test
    public void testDeleteNullIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    public void testDeleteSameIdTwiceThrows() {
        // The second delete fails because the contact is already gone
        service.deleteContact("1001");
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("1001"));
    }

    @Test
    public void testIdCanBeReusedAfterDelete() {
        // Once a contact is deleted, its ID is free to use again
        service.deleteContact("1001");
        Contact newContact = new Contact("1001", "Jane", "Doe", "8165559999", "789 Elm St");
        service.addContact(newContact);
        assertSame(newContact, service.getContact("1001"));
    }

    // ---------- Update firstName, lastName, phone, and address by contact ID ----------

    @Test
    public void testUpdateFirstName() {
        service.updateFirstName("1001", "John");
        assertEquals("John", service.getContact("1001").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.updateLastName("1001", "Smith");
        assertEquals("Smith", service.getContact("1001").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.updatePhone("1001", "9135550000");
        assertEquals("9135550000", service.getContact("1001").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.updateAddress("1001", "456 Oak Ave");
        assertEquals("456 Oak Ave", service.getContact("1001").getAddress());
    }

    @Test
    public void testUpdateMissingIdThrows() {
        // No contact has the ID "9999", so every update should fail
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("9999", "John"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("9999", "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("9999", "9135550000"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("9999", "456 Oak Ave"));
    }

    @Test
    public void testUpdateWithInvalidValuesThrows() {
        // The service uses the Contact setters, so null and too-long values fail
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1001", "Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1001", "Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1001", "123"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1001", null));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("1001", "1234567890123456789012345678901"));
    }

    @Test
    public void testFailedUpdateLeavesContactUnchanged() {
        // A failed update should not change any saved values
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1001", "abc"));
        Contact stored = service.getContact("1001");
        assertNotNull(stored);
        assertEquals("Nick", stored.getFirstName());
        assertEquals("Akers", stored.getLastName());
        assertEquals("8165551234", stored.getPhone());
        assertEquals("123 Main St", stored.getAddress());
    }
}
