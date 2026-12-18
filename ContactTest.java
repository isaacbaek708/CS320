import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
    private Contact validContact() {
        return new Contact("C123", "Alex", "Smith", "1234567890", "12 Main Street");
    }

    @Test
    public void createsContactWithAllFields() {
        Contact contact = validContact();
        assertEquals("C123", contact.getContactId());
        assertEquals("Alex", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("12 Main Street", contact.getAddress());
    }

    @Test
    public void contactIdMustBeValidAndCannotChange() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "Alex", "Smith", "1234567890", "Address"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "Alex", "Smith", "1234567890", "Address"));
        assertEquals(10, new Contact("1234567890", "Alex", "Smith", "1234567890", "Address")
                .getContactId().length());
        // Contact ID is final and has no setter, so it cannot be updated.
    }

    @Test
    public void firstNameMustBeValidIncludingUpdates() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", null, "Smith", "1234567890", "Address"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "12345678901", "Smith", "1234567890", "Address"));
        Contact contact = validContact();
        contact.setFirstName("1234567890");
        assertEquals("1234567890", contact.getFirstName());
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901"));
        assertEquals("1234567890", contact.getFirstName());
    }

    @Test
    public void lastNameMustBeValidIncludingUpdates() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", null, "1234567890", "Address"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "12345678901", "1234567890", "Address"));
        Contact contact = validContact();
        contact.setLastName("1234567890");
        assertEquals("1234567890", contact.getLastName());
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertEquals("1234567890", contact.getLastName());
    }

    @Test
    public void phoneMustBeExactlyTenDigitsIncludingUpdates() {
        for (String invalid : new String[] {null, "123456789", "12345678901", "12345abc90", "123-456-7890"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("1", "Alex", "Smith", invalid, "Address"));
        }
        Contact contact = validContact();
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abcdefghij"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals("0987654321", contact.getPhone());
    }

    @Test
    public void addressMustBeValidIncludingUpdates() {
        String thirtyCharacters = "123456789012345678901234567890";
        String thirtyOneCharacters = thirtyCharacters + "1";
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "Smith", "1234567890", null));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "Smith", "1234567890", thirtyOneCharacters));
        Contact contact = validContact();
        contact.setAddress(thirtyCharacters);
        assertEquals(thirtyCharacters, contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(thirtyOneCharacters));
        assertEquals(thirtyCharacters, contact.getAddress());
    }
}
