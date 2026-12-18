import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private Contact makeContact(String id) {
        return new Contact(id, "Alex", "Smith", "1234567890", "12 Main Street");
    }

    @Test
    public void addsContactWithUniqueId() {
        ContactService service = new ContactService();
        Contact first = makeContact("C1");
        service.addContact(first);
        service.addContact(makeContact("C2"));
        assertSame(first, service.getContact("C1"));
        assertNotNull(service.getContact("C2"));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(makeContact("C1")));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
        assertSame(first, service.getContact("C1"));
    }

    @Test
    public void deletesContactById() {
        ContactService service = new ContactService();
        service.addContact(makeContact("C1"));
        service.addContact(makeContact("C2"));
        service.deleteContact("C1");
        assertNull(service.getContact("C1"));
        assertNotNull(service.getContact("C2"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("C1"));
    }

    @Test
    public void updatesAllAllowedFieldsById() {
        ContactService service = new ContactService();
        service.addContact(makeContact("C1"));
        service.addContact(makeContact("C2"));
        service.updateFirstName("C1", "Taylor");
        service.updateLastName("C1", "Jones");
        service.updatePhone("C1", "0987654321");
        service.updateAddress("C1", "99 Oak Avenue");
        Contact updated = service.getContact("C1");
        assertEquals("C1", updated.getContactId());
        assertEquals("Taylor", updated.getFirstName());
        assertEquals("Jones", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("99 Oak Avenue", updated.getAddress());
        assertEquals("Alex", service.getContact("C2").getFirstName());
    }

    @Test
    public void updatesRejectMissingIdsAndInvalidValues() {
        ContactService service = new ContactService();
        service.addContact(makeContact("C1"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("missing", "Taylor"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("missing", "Jones"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("missing", "0987654321"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("missing", "New address"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C1", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C1", "12345678901"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C1", "123"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("C1", "1234567890123456789012345678901"));
        assertEquals("Alex", service.getContact("C1").getFirstName());
        assertEquals("Smith", service.getContact("C1").getLastName());
        assertEquals("1234567890", service.getContact("C1").getPhone());
        assertEquals("12 Main Street", service.getContact("C1").getAddress());
    }
}
