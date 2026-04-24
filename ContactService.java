import java.util.HashMap;
import java.util.Map;

// service layer for managing a collection of Contact objects.
// all field-level validation lives in Contact — this class is only responsible
// for lookup by ID, uniqueness, and delegating updates to the right Contact.
public class ContactService {

    // HashMap keyed by contactId gives O(1) add / delete / update.
    // using the ID as the key also enforces uniqueness as a natural side effect.
    private final Map<String, Contact> contacts = new HashMap<>();

    // uniqueness check happens here, before put(), so the same ID can never
    // be inserted twice. tested by testAddDuplicateId in ContactServiceTest.
    public void addContact(Contact contact) {
        if (contact == null || contact.getContactId() == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.remove(contactId);
    }

    // the four update* methods below all follow the same shape:
    //   1. resolve the contactId via getContact() — throws if not found
    //   2. delegate to the matching Contact setter — throws if the new value is invalid
    // any IllegalArgumentException thrown from here originates in one of those two places.

    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }

    // private on purpose — the spec does not list "get a contact" as a service operation,
    // so the stored Contact is never handed out to callers. this helper just centralizes
    // the "not found" check so the four update* methods above stay small and identical.
    private Contact getContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        return contacts.get(contactId);
    }
}
