/*
 * ContactTest.java
 * CS 320 Project One
 * Author: Nicholas Akers
 *
 * JUnit 5 tests for the Contact class. Each rule is tested three ways:
 * at the limit (should pass), one character past the limit (should fail),
 * and with null (should fail).
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // Builds a valid contact, so each test only changes the one value it checks
    private Contact validContact() {
        return new Contact("1234567890", "Nick", "Akers", "8165551234", "123 Main St");
    }

    // ---------- Valid creation ----------

    @Test
    public void testContactCreatedWithValidValues() {
        // Every getter should return the value passed to the constructor
        Contact contact = validContact();
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Nick", contact.getFirstName());
        assertEquals("Akers", contact.getLastName());
        assertEquals("8165551234", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    public void testContactAcceptsMaxLengthValues() {
        // Every value is exactly at its limit, which is allowed
        Contact contact = new Contact("ABCDEFGHIJ", "Abcdefghij", "Klmnopqrst",
                "0123456789", "123456789012345678901234567890");
        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(10, contact.getPhone().length());
        assertEquals(30, contact.getAddress().length());
    }

    // ---------- Contact ID: not null, 10 characters max, not updatable ----------
    // Unique IDs are handled by ContactService and tested in
    // ContactServiceTest.testAddDuplicateIdThrows

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "Nick", "Akers", "8165551234", "123 Main St"));
    }

    @Test
    public void testContactIdTooLong() {
        // 11 characters is one over the limit
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "Nick", "Akers", "8165551234", "123 Main St"));
    }

    @Test
    public void testContactIdIsNotUpdatable() {
        // The class should have no setContactId method. Asking Java for a
        // method that does not exist throws NoSuchMethodException.
        assertThrows(NoSuchMethodException.class,
                () -> Contact.class.getMethod("setContactId", String.class));
    }

    // ---------- First name: not null, 10 characters max ----------

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", null, "Akers", "8165551234", "123 Main St"));
    }

    @Test
    public void testFirstNameTooLong() {
        // 11 characters
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Abcdefghijk", "Akers", "8165551234", "123 Main St"));
    }

    // ---------- Last name: not null, 10 characters max ----------

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", null, "8165551234", "123 Main St"));
    }

    @Test
    public void testLastNameTooLong() {
        // 11 characters
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Abcdefghijk", "8165551234", "123 Main St"));
    }

    // ---------- Phone: not null, exactly 10 digits ----------

    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", null, "123 Main St"));
    }

    @Test
    public void testPhoneTooShort() {
        // 9 digits
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "816555123", "123 Main St"));
    }

    @Test
    public void testPhoneTooLong() {
        // 11 digits
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "81655512345", "123 Main St"));
    }

    @Test
    public void testPhoneContainsNonDigits() {
        // Both values are 10 characters long, but letters and dashes are not digits
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "816555123a", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "816-555-12", "123 Main St"));
    }

    // ---------- Address: not null, 30 characters max ----------

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "8165551234", null));
    }

    @Test
    public void testAddressTooLong() {
        // 31 characters
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Nick", "Akers", "8165551234", "1234567890123456789012345678901"));
    }

    // ---------- Setters: the same rules apply when fields are updated ----------

    @Test
    public void testSettersUpdateValidValues() {
        // Each setter should replace the old value with the new one
        Contact contact = validContact();
        contact.setFirstName("John");
        contact.setLastName("Smith");
        contact.setPhone("9135550000");
        contact.setAddress("456 Oak Ave");

        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("9135550000", contact.getPhone());
        assertEquals("456 Oak Ave", contact.getAddress());
    }

    @Test
    public void testSettersRejectNull() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }

    @Test
    public void testSettersRejectInvalidValues() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress("1234567890123456789012345678901"));
    }

    @Test
    public void testFailedSetLeavesOriginalValue() {
        // A failed update should not change the value that was already saved
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abc"));
        assertEquals("Nick", contact.getFirstName());
        assertEquals("8165551234", contact.getPhone());
    }
}
