package contactService;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	private ContactService service;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
    }

    private Contact newContact(String id) {
        return new Contact(id, "John", "Smith", "1234567890", "123 Main Street");
    }

    // ---------- Add tests ----------
    @Test
    public void testAddContactSuccess() {
        Contact contact = newContact("1");
        service.addContact(contact);
        assertEquals(contact, service.getContact("1"));
    }

    @Test
    public void testAddDuplicateIdThrows() {
        service.addContact(newContact("1"));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(newContact("1")));
    }

    @Test
    public void testAddMultipleUniqueContacts() {
        service.addContact(newContact("1"));
        service.addContact(newContact("2"));
        service.addContact(newContact("3"));
        assertEquals(3, serviceSize());
    }

    @Test
    public void testAddNullContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---------- Delete tests ----------
    @Test
    public void testDeleteContactSuccess() {
        service.addContact(newContact("1"));
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    public void testDeleteNonexistentIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    public void testDeleteNullIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    // ---------- Update tests ----------
    @Test
    public void testUpdateFirstName() {
        service.addContact(newContact("1"));
        service.updateFirstName("1", "Jane");
        assertEquals("Jane", service.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(newContact("1"));
        service.updateLastName("1", "Doe");
        assertEquals("Doe", service.getContact("1").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(newContact("1"));
        service.updatePhone("1", "0987654321");
        assertEquals("0987654321", service.getContact("1").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(newContact("1"));
        service.updateAddress("1", "456 Oak Avenue");
        assertEquals("456 Oak Avenue", service.getContact("1").getAddress());
    }

    @Test
    public void testUpdateNonexistentIdThrows() {
        assertThrows(NullPointerException.class, () -> service.updateFirstName("999", "Jane"));
    }

    @Test
    public void testUpdateRejectsInvalidValues() {
        service.addContact(newContact("1"));
        // invalid first name (too long) must be rejected by the Contact setter
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", "12345678901"));
        // invalid phone (not 10 digits) must be rejected
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
    }

    // Small helper to count contacts in the service
    private int serviceSize() {
        int count = 0;
        for (int i = 0; i < 100; i++) {
            if (service.getContact(String.valueOf(i)) != null) {
                count++;
            }
        }
        return count;
    }
}