public class Contact {

    // contactId is final — per spec it cannot be changed after creation,
    // so there is intentionally no setter for it below
    private final String contactId;

    // mutable fields, each validated by its own setter
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // constructor delegates to the setters (except for contactId) so the
    // validation rules live in one place — ContactService.update* methods
    // hit the exact same setters, which keeps the rules from drifting
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }
        this.contactId = contactId;

        // reuse setter validation instead of duplicating the checks here
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    // getters & setters //

    // no setContactId — field is final and the spec forbids changing it
    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    // called from the constructor AND from ContactService.updateFirstName
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    // called from the constructor AND from ContactService.updateLastName
    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    // regex \d{10} enforces exactly 10 numeric digits — no dashes, spaces,
    // or letters. this is stricter than a plain length check and is tested
    // by testPhoneTooShort / testPhoneTooLong in ContactTest
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }
        this.address = address;
    }
}
