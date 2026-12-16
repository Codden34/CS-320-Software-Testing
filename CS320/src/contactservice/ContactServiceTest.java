package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService contactService;
    private Contact contact;

    // Creates a new contact service and contact before each test.
    @BeforeEach
    void setUp() {
        contactService = new ContactService();

        contact = new Contact(
            "C001",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );
    }

    // Checks that a contact can be added successfully.
    @Test
    void testAddContact() {
        contactService.addContact(contact);

        assertEquals("C001",
            contactService.getContact("C001").getContactId());
    }

    // Checks that multiple contacts can be stored.
    @Test
    void testAddMultipleContacts() {
        contactService.addContact(contact);

        Contact secondContact = new Contact(
            "C002",
            "James",
            "Johnson",
            "9876543210",
            "456 Main Street"
        );

        contactService.addContact(secondContact);

        assertEquals("John",
            contactService.getContact("C001").getFirstName());

        assertEquals("James",
            contactService.getContact("C002").getFirstName());
    }

    // Checks that contacts cannot share the same ID.
    @Test
    void testDuplicateContactId() {
        contactService.addContact(contact);

        Contact duplicate = new Contact(
            "C001",
            "James",
            "Johnson",
            "9876543210",
            "456 Main Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> contactService.addContact(duplicate));

        assertSame(contact, contactService.getContact("C001"));
    }

    // Checks that a null contact cannot be added.
    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.addContact(null));
    }

    // Checks that an existing contact can be deleted.
    @Test
    void testDeleteContact() {
        contactService.addContact(contact);

        contactService.deleteContact("C001");

        assertThrows(IllegalArgumentException.class,
            () -> contactService.getContact("C001"));
    }

    // Checks that deleting a nonexistent contact is rejected.
    @Test
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.deleteContact("C999"));
    }

    // Checks that a deleted contact ID can be used again.
    @Test
    void testReuseDeletedContactId() {
        contactService.addContact(contact);
        contactService.deleteContact("C001");

        Contact replacement = new Contact(
            "C001",
            "James",
            "Smith",
            "9876543210",
            "456 Main Street"
        );

        contactService.addContact(replacement);

        assertEquals("James",
            contactService.getContact("C001").getFirstName());
    }

    // Checks that the first name can be updated.
    @Test
    void testUpdateFirstName() {
        contactService.addContact(contact);

        contactService.updateFirstName("C001", "James");

        assertEquals("James",
            contactService.getContact("C001").getFirstName());
    }

    // Checks that the last name can be updated.
    @Test
    void testUpdateLastName() {
        contactService.addContact(contact);

        contactService.updateLastName("C001", "Johnson");

        assertEquals("Johnson",
            contactService.getContact("C001").getLastName());
    }

    // Checks that the phone number can be updated.
    @Test
    void testUpdatePhone() {
        contactService.addContact(contact);

        contactService.updatePhone("C001", "9876543210");

        assertEquals("9876543210",
            contactService.getContact("C001").getPhone());
    }

    // Checks that the address can be updated.
    @Test
    void testUpdateAddress() {
        contactService.addContact(contact);

        contactService.updateAddress("C001", "456 Main Street");

        assertEquals("456 Main Street",
            contactService.getContact("C001").getAddress());
    }

    // Checks that an invalid first name cannot be saved.
    @Test
    void testUpdateInvalidFirstName() {
        contactService.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateFirstName(
                "C001", "Christopher"));

        assertEquals("John", contact.getFirstName());
    }

    // Checks that a null last name cannot be saved.
    @Test
    void testUpdateInvalidLastName() {
        contactService.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateLastName(
                "C001", null));

        assertEquals("Smith", contact.getLastName());
    }

    // Checks that letters cannot be used in a phone number.
    @Test
    void testUpdateInvalidPhone() {
        contactService.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updatePhone(
                "C001", "12345ABCDE"));

        assertEquals("1234567890", contact.getPhone());
    }

    // Checks that an address cannot be updated to null.
    @Test
    void testUpdateInvalidAddress() {
        contactService.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateAddress(
                "C001", null));

        assertEquals("123 Main Street", contact.getAddress());
    }

    // Checks that updating a nonexistent contact is rejected.
    @Test
    void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateFirstName(
                "C999", "James"));
    }

    // Checks that a null ID cannot be used to find a contact.
    @Test
    void testGetContactNullId() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.getContact(null));
    }

    // Checks that updates do not change the contact ID.
    @Test
    void testContactIdRemainsUnchanged() {
        contactService.addContact(contact);

        contactService.updateFirstName("C001", "James");
        contactService.updateLastName("C001", "Johnson");
        contactService.updatePhone("C001", "9876543210");
        contactService.updateAddress("C001", "456 Main Street");

        assertEquals("C001", contact.getContactId());

        assertEquals("James", contact.getFirstName());
        assertEquals("Johnson", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("456 Main Street", contact.getAddress());
    }
}

