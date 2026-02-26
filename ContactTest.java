import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    @Test
    void createContact_validFields_success() {
        Contact c = new Contact("C1", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("C1", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    void contactId_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "John", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void contactId_tooLong_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "John", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void firstName_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", null, "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void firstName_tooLong_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "ABCDEFGHIJK", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    void lastName_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", null, "1234567890", "123 Main St"));
    }

    @Test
    void lastName_tooLong_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "ABCDEFGHIJK", "1234567890", "123 Main St"));
    }

    @Test
    void phone_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "Doe", null, "123 Main St"));
    }

    @Test
    void phone_not10Digits_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "Doe", "12345", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "Doe", "123456789A", "123 Main St"));
    }

    @Test
    void address_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "Doe", "1234567890", null));
    }

    @Test
    void address_tooLong_throws() {
        String longAddr = "1234567890123456789012345678901"; // 31 chars
        assertEquals(31, longAddr.length());
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C1", "John", "Doe", "1234567890", longAddr));
    }

    @Test
    void setters_validateAndUpdate() {
        Contact c = new Contact("C1", "John", "Doe", "1234567890", "123 Main St");
        c.setFirstName("Jane");
        c.setLastName("Smith");
        c.setPhone("0987654321");
        c.setAddress("456 Oak Ave");

        assertEquals("Jane", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("456 Oak Ave", c.getAddress());
    }
}
