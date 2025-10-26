// Steven Davis
// September 19, 2025
// CS 320

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest {
	
	private ContactService service;
	private Contact contact;
	
	@BeforeEach
	public void setUp() {
		contact = new Contact("001", "Brian", "Dover", "1458694032", "21 Apple Rd");
	}

	// test the contact creation constructors
	@Test
	public void testContactCreation() {
		Contact contact = new Contact("001", "Brian", "Dover", "1458694032", "21 Apple Rd");
		assertEquals("001", contact.getContactId());
		assertEquals("Brian", contact.getFirstName());
		assertEquals("Dover", contact.getLastName());
		assertEquals("1458694032", contact.getPhone());
		assertEquals("21 Apple Rd", contact.getAddress());
	}
	// test if contact Id is null
	@Test
	public void testNullContactId() {
		assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Brian", "Dover", "1458694032", "21 Apple Rd"));
	}
	// test the first name null or over length
	@Test
	public void testFirstNameNullOrOverLength() {
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", null, "Dover", "1458694032", "21 Apple Rd"));
		
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "TooLongOfName", "Dover", "1458694032", "21 Apple Rd"));	
	}
	// test the last name if null or over length
	@Test
	public void testLastNameNullOrOverLength() {
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", null, "1458694032", "21 Apple Rd"));
		
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", "ToLongOfName", "1458694032", "21 Apple Rd"));
	}
	// test the invalid phone options
	@Test 
	public void testInvalidPhone() {
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", "Dover", "145", "21 Apple Rd"));
		
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", "Dover", "145869403244465", "21 Apple Rd"));
		
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", "Dover", null, "21 Apple Rd"));
	}
	// test the invalid address seeing if it wont accept
	@Test
	public void testInvalidAddress() {
		assertThrows(IllegalArgumentException.class, () -> new Contact("001", "Brian", "Dover", "1458694032", null));
		
		assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Brian", "Dover", "1458694032", "This address does not work and will faill this test"));
	}

	
 
	// test the setter Invalid catches
	@Test
	public void testSettersInvalid() {
		assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setPhone("452"));
		assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
	}
	// test if the Id will try to change it shouldn't be able to
	@Test
	public void testContactIdNotAbleToSet() {
		Contact contact = new Contact("987", "Brian", "Dover", "1458694032", "21 Apple Rd");
		
		assertEquals("987", contact.getContactId());
	}
 
	// test the setters valid is working
	@Test
	public void testSettersValid() {
		contact.setFirstName("Brian");
		assertEquals("Brian", contact.getFirstName());
		
		contact.setLastName("Dover");
		assertEquals("Dover", contact.getLastName());
		
		contact.setPhone("1458694032");
		assertEquals("1458694032", contact.getPhone());
		
		contact.setAddress("21 Apple Rd");
		assertEquals("21 Apple Rd", contact.getAddress());
	}
}
