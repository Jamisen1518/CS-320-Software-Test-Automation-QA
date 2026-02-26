import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * In-memory ContactService.
 * Requirements:
 * - add contacts with unique ID
 * - delete contacts per contactId
 * - update firstName, lastName, phone, address per contactId
 */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("contact cannot be null.");
        }
        String id = contact.getContactId();
        if (contacts.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate contactId: " + id);
        }
        contacts.put(id, contact);
    }

    public void deleteContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null.");
        }
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("No contact found for contactId: " + contactId);
        }
    }

    public void updateFirstName(String contactId, String firstName) {
        getRequired(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        getRequired(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        getRequired(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        getRequired(contactId).setAddress(address);
    }

    public Contact getContact(String contactId) {
        if (contactId == null) return null;
        return contacts.get(contactId);
    }

    public Map<String, Contact> getAllContactsReadOnly() {
        return Collections.unmodifiableMap(contacts);
    }

    private Contact getRequired(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null.");
        }
        Contact c = contacts.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("No contact found for contactId: " + contactId);
        }
        return c;
    }
}
