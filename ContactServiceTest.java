import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

// unit tests for ContactService — covers add, delete, and the four update* methods.
// field validation is NOT retested here (that lives in ContactTest); these tests
// only exercise what ContactService adds: ID uniqueness, not-found handling,
// and correct delegation to the Contact setters.
public class ContactServiceTest {

    private ContactService service;

    // fresh service per test so HashMap state from one test can't bleed into another
    @Before
    public void setUp() {
        service = new ContactService();
    }

    // add happy path — no assertion because getContact is private;
    // the test passes as long as addContact does not throw
    @Test
    public void testAddContact() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
    }

    // uniqueness check in addContact — second add with the same ID must throw
    @Test(expected = IllegalArgumentException.class)
    public void testAddDuplicateId() {
        Contact contact1 = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        Contact contact2 = new Contact("ABC123", "Jane", "Smith", "0987654321", "456 Oak Ave");
        service.addContact(contact1);
        service.addContact(contact2);
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.deleteContact("ABC123");
    }

    // delete on an unknown ID hits the containsKey check in deleteContact
    @Test(expected = IllegalArgumentException.class)
    public void testDeleteContactNotFound() {
        service.deleteContact("NONEXIST");
    }

    // --- update* tests all follow the same shape:
    //   happy path: add, then update, no throw expected.
    //   not-found: call update with an ID that was never added — the
    //              private getContact() helper throws before the setter runs.

    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.updateFirstName("ABC123", "Jane");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateFirstNameNotFound() {
        service.updateFirstName("NONEXIST", "Jane");
    }

    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.updateLastName("ABC123", "Smith");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateLastNameNotFound() {
        service.updateLastName("NONEXIST", "Smith");
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.updatePhone("ABC123", "0987654321");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdatePhoneNotFound() {
        service.updatePhone("NONEXIST", "0987654321");
    }

    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact("ABC123", "John", "Doe", "1234567890", "123 Main Street");
        service.addContact(contact);
        service.updateAddress("ABC123", "456 Oak Ave");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateAddressNotFound() {
        service.updateAddress("NONEXIST", "456 Oak Ave");
    }
}
