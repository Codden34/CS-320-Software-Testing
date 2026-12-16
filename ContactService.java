package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    // Stores contacts using their unique contact IDs.
    private final Map<String, Contact> contacts = new HashMap<>();

    // Adds a contact after checking that the ID is unique.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }

        String contactId = contact.getContactId();

        if (contacts.containsKey(contactId)) {
            throw new IllegalArgumentException(
                "A contact with this ID already exists.");
        }

        contacts.put(contactId, contact);
    }

    // Finds and returns a contact using its ID.
    public Contact getContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        return contacts.get(contactId);
    }

    // Deletes an existing contact using its ID.
    public void deleteContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        contacts.remove(contactId);
    }

    // Updates the first name of an existing contact.
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    // Updates the last name of an existing contact.
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    // Updates the phone number of an existing contact.
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    // Updates the address of an existing contact.
    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }
}



