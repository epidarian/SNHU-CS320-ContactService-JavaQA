import static org.junit.Assert.*;
import org.junit.Test;

// unit tests for Contact — every validation rule in the constructor and setters
// has at least one test. contactId is validated only through the constructor
// since the field is final and has no setter.
public class ContactTest {

    // happy path: confirms all five getters return the values passed to the constructor
    @Test
    public void testContactCreationValid() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        assertEquals("ABC123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // --- contactId validation (constructor-only; field is final) ---

    @Test(expected = IllegalArgumentException.class)
    public void testContactIdNull() {
        new Contact(null, "John", "Doe", "1234567890", "123 Main Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testContactIdTooLong() {
        // 11 chars — one past the 10-char limit
        new Contact("12345678901", "John", "Doe", "1234567890", "123 Main Street");
    }

    // --- firstName validation (also exercises the setter path via the constructor) ---

    @Test(expected = IllegalArgumentException.class)
    public void testFirstNameNull() {
        new Contact("ABC123", null, "Doe", "1234567890", "123 Main Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFirstNameTooLong() {
        // 11 chars — trips the > 10 check in setFirstName
        new Contact("ABC123", "JohnJacobJr", "Doe", "1234567890", "123 Main Street");
    }

    // --- lastName validation ---

    @Test(expected = IllegalArgumentException.class)
    public void testLastNameNull() {
        new Contact("ABC123", "John", null, "1234567890", "123 Main Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLastNameTooLong() {
        new Contact("ABC123", "John", "DoeRayMeFah", "1234567890", "123 Main Street");
    }

    // --- phone validation — regex \d{10} means EXACTLY 10 digits ---

    @Test(expected = IllegalArgumentException.class)
    public void testPhoneNull() {
        new Contact("ABC123", "John", "Doe", null, "123 Main Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPhoneTooShort() {
        // 9 digits — fails the {10} quantifier
        new Contact("ABC123", "John", "Doe", "123456789", "123 Main Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPhoneTooLong() {
        // 11 digits — also fails {10}, proving the regex anchors both ends
        new Contact("ABC123", "John", "Doe", "12345678901", "123 Main Street");
    }

    // --- address validation ---

    @Test(expected = IllegalArgumentException.class)
    public void testAddressNull() {
        new Contact("ABC123", "John", "Doe", "1234567890", null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddressTooLong() {
        // 31 chars — one past the 30-char limit
        new Contact("ABC123", "John", "Doe", "1234567890", "1234567890123456789012345678901");
    }

    // --- setter tests — confirm the four mutable fields can be changed after construction.
    // no setter test for contactId because that field is final by design.

    @Test
    public void testSetFirstName() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    public void testSetLastName() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    public void testSetPhone() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    @Test
    public void testSetAddress() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());
    }
}
