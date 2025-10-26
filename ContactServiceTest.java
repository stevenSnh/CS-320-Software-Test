// Steven Davis 
// September 19, 2025
// CS 320

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    // Runs a fresh contact before each test
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact("001", "Brian", "Dover", "1458694032", "21 Apple Rd");
        service.addContact(contact);
    }

    // tests to add a contact
    @Test
    public void testAddContactSuccess() {
        Contact newContact = new Contact("002", "Anna", "Lower", "0987654321", "3 Maple St");
        service.addContact(newContact);
        assertDoesNotThrow(() -> service.updateFirstName("002", "Annet"));
    }

    // test to add the duplicate contact should fail
    @Test
    public void testAddDuplicateContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact));
    }

    // test on deleting contact
    @Test
    public void testDeleteContact() {
        service.deleteContact("001");
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("001", "James"));
    }

    // test to update frist name
    @Test
    public void testUpdateFirstName() {
        service.updateFirstName("001", "Brian");
        assertEquals("Brian", contact.getFirstName());
    }

    // test to update last name
    @Test
    public void testUpdateLastName() {
        service.updateLastName("001", "Dover");
        assertEquals("Dover", contact.getLastName());
    }

    // test to update phone
    @Test
    public void testUpdatePhone() {
        service.updatePhone("001", "1458694032");
        assertEquals("1458694032", contact.getPhone());
    }

    // test to update address
    @Test 
    public void testUpdateAddress() {
        service.updateAddress("001", "21 Apple Rd");
        assertEquals("21 Apple Rd", contact.getAddress());
    }

    // test invalid phone update
    @Test
    public void testInvalidPhoneUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("001", "53256"));
    }

    // test invalid address update
    @Test
    public void testInvalidAddressUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("001", null));
    }

    // test invalid first name update
    @Test
    public void testInvalidFirstNameUpdate() {
        String longName = "ThisNameIsWayTooLong";
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("001", longName));
    }

    // test invalid last name update
    @Test
    public void testInvalidLastNameUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("001", null));
    }
}
