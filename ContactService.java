package contactService;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
	// In-memory storage: contact ID -> Contact object
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a contact; the ID must be unique
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                "Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact per contact ID
    public void deleteContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        contacts.remove(contactId);
    }

    // Update fields per contact ID
    public void updateFirstName(String contactId, String firstName) {
        contacts.get(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        contacts.get(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        contacts.get(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        contacts.get(contactId).setAddress(address);
    }

    // Helper for tests: look up a contact by ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
