import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    @Test
    void addContact_uniqueId_success() {
        ContactService service = new ContactService();
        Contact c = new Contact("C1", "John", "Doe", "1234567890", "123 Main St");
        service.addContact(c);

        assertNotNull(service.getContact("C1"));
        assertEquals("John", service.getContact("C1").getFirstName());
    }

    @Test
    void addContact_duplicateId_throws() {
        ContactService service = new ContactService();
        service.addContact(new Contact("C1", "John", "Doe", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(new Contact("C1", "Jane", "Smith", "0987654321", "456 Oak Ave")));
    }

    @Test
    void deleteContact_existing_success() {
        ContactService service = new ContactService();
        service.addContact(new Contact("C1", "John", "Doe", "1234567890", "123 Main St"));

        service.deleteContact("C1");
        assertNull(service.getContact("C1"));
    }

    @Test
    void deleteContact_missing_throws() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NOPE"));
    }

    @Test
    void updateFields_byId_success() {
        ContactService service = new ContactService();
        service.addContact(new Contact("C1", "John", "Doe", "1234567890", "123 Main St"));

        service.updateFirstName("C1", "Jane");
        service.updateLastName("C1", "Smith");
        service.updatePhone("C1", "0987654321");
        service.updateAddress("C1", "456 Oak Ave");

        Contact updated = service.getContact("C1");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());
    }

    @Test
    void update_missingId_throws() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("NOPE", "Jane"));
    }
}
