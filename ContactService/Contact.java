/*
 * Contact.java
 * CS 320 Project One
 * Author: Nicholas Akers
 *
 * Holds the data for one contact. Every value is checked when the contact
 * is created and when a field is updated, so a Contact can never hold a
 * value that breaks the customer's rules.
 */
public class Contact {

    // Length limits from the customer requirements
    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 10;
    private static final int MAX_ADDRESS_LENGTH = 30;

    // The ID is final and has no setter, so it cannot change after the
    // contact is created
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Creates a contact. Throws IllegalArgumentException if any value
     * breaks a rule:
     *   contactId: not null, 10 characters max
     *   firstName: not null, 10 characters max
     *   lastName:  not null, 10 characters max
     *   phone:     not null, exactly 10 digits
     *   address:   not null, 30 characters max
     */
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        this.contactId = validateText(contactId, MAX_ID_LENGTH, "Contact ID");
        this.firstName = validateText(firstName, MAX_NAME_LENGTH, "First name");
        this.lastName = validateText(lastName, MAX_NAME_LENGTH, "Last name");
        this.phone = validatePhone(phone);
        this.address = validateText(address, MAX_ADDRESS_LENGTH, "Address");
    }

    // ---------- Getters ----------
    // Each getter returns the current value of one field.

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // ---------- Setters ----------
    // Each setter checks the new value before saving it. If the check
    // fails, an exception is thrown and the old value stays.
    // There is no setter for contactId on purpose.

    public void setFirstName(String firstName) {
        this.firstName = validateText(firstName, MAX_NAME_LENGTH, "First name");
    }

    public void setLastName(String lastName) {
        this.lastName = validateText(lastName, MAX_NAME_LENGTH, "Last name");
    }

    public void setPhone(String phone) {
        this.phone = validatePhone(phone);
    }

    public void setAddress(String address) {
        this.address = validateText(address, MAX_ADDRESS_LENGTH, "Address");
    }

    // ---------- Validation helpers ----------

    // Checks a text field. Throws if the value is null or longer than
    // maxLength. Returns the value so it can be checked and saved in one line.
    private static String validateText(String value, int maxLength, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " cannot be longer than " + maxLength + " characters");
        }
        return value;
    }

    // Checks the phone number. Throws if it is null or is not exactly
    // 10 digits. The pattern "\\d{10}" matches 10 digits (0 to 9) and
    // nothing else, so letters, spaces, and dashes all fail.
    private static String validatePhone(String phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        if (!phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone must be exactly 10 digits");
        }
        return phone;
    }
}
