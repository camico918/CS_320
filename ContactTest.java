package contactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
	// Helper to build a valid contact for tests
    private Contact validContact() {
        return new Contact("1234567890", "John", "Smith",
                           "1234567890", "123 Main Street");
    }
 // Valid contact is created successfully
    @Test
    public void testValidContactCreated() {
        Contact contact = validContact();
        assertEquals("1234567890", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // ---------- Contact ID tests ----------
    @Test
    public void testContactIdNullThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith", "1234567890", "123 Main Street"));
    }

    @Test
    public void testContactIdTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith", "1234567890", "123 Main Street"));
    }

    @Test
    public void testContactIdExactlyTenCharsOk() {
        Contact contact = new Contact("1234567890", "John", "Smith",
                                     "1234567890", "123 Main Street");
        assertEquals("1234567890", contact.getContactId());
    }

    // Contact ID is not updatable: there is no setter, so the ID
    // stays the same no matter what happens to other fields
    @Test
    public void testContactIdNotUpdatable() {
        Contact contact = validContact();
        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Avenue");
        assertEquals("1234567890", contact.getContactId());
    }

    // ---------- First name tests ----------
    @Test
    public void testFirstNameNullThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
    }

    @Test
    public void testFirstNameTooLongThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901"));
    }

    @Test
    public void testFirstNameExactlyTenCharsOk() {
        Contact contact = validContact();
        contact.setFirstName("0123456789");
        assertEquals("0123456789", contact.getFirstName());
    }

    // ---------- Last name tests ----------
    @Test
    public void testLastNameNullThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
    }

    @Test
    public void testLastNameTooLongThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
    }

    @Test
    public void testLastNameExactlyTenCharsOk() {
        Contact contact = validContact();
        contact.setLastName("0123456789");
        assertEquals("0123456789", contact.getLastName());
    }

    // ---------- Phone tests ----------
    @Test
    public void testPhoneNullThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
    }

    @Test
    public void testPhoneTooShortThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
    }

    @Test
    public void testPhoneTooLongThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
    }

    @Test
    public void testPhoneWithLettersThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345abcde"));
    }

    @Test
    public void testPhoneExactlyTenDigitsOk() {
        Contact contact = validContact();
        contact.setPhone("5551234567");
        assertEquals("5551234567", contact.getPhone());
    }

    // ---------- Address tests ----------
    @Test
    public void testAddressNullThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }

    @Test
    public void testAddressTooLongThrows() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () ->
            contact.setAddress("123 Main Street Extended Very Long Address"));
    }

    @Test
    public void testAddressExactlyThirtyCharsOk() {
        Contact contact = validContact();
        contact.setAddress("123456789012345678901234567890"); // 30 chars
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }
}
