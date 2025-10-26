// Steven Davis
// September 18, 2025
// CS 320
import java.util.HashMap;
import java.util.Map;


public class ContactService {
	// create Hash map of contacts list to store contacts using their Id as key
	private final Map<String, Contact> contacts = new HashMap<>();
	
	// Method to validate input
	private boolean validateInput(String item, int length) {
	    return item != null && item.length() <= length;
	}
	
	//Method to add new contact to Hash map if Id is unique
	public void addContact(Contact contact) {
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact ID already exists.");
		}
		contacts.put(contact.getContactId(), contact);
	}
	
	// Method to delete contact by contact Id if there is one
	public void deleteContact(String contactId) {
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact Not Found.");
		}
		contacts.remove(contactId);
	}
	
	// method to update the first name of the contact Id
	public void updateFirstName(String contactId, String firstName) {
	    if (!validateInput(firstName, 10)) {
	        throw new IllegalArgumentException("Invalid first name.");
	    }
	    Contact contact = getContact(contactId);
	    contact.setFirstName(firstName);
	}
	
	
	// method to update last name of contact Id
	public void updateLastName(String contactId, String lastName) {
	    if (!validateInput(lastName, 10)) {
	        throw new IllegalArgumentException("Invalid first name.");
	    }
	    Contact contact = getContact(contactId);
	    contact.setLastName(lastName);
	}
	
	
	// method to update Phone number of contact Id
	public void updatePhone(String contactId, String phone) {
	    if (!validateInput(phone, 10)) {
	        throw new IllegalArgumentException("Invalid phone number.");
	    }
	    Contact contact = getContact(contactId);
	    contact.setPhone(phone);
	}
	 
	// method to update address of contact Id
	public void updateAddress(String contactId, String address) {
	    if (!validateInput(address, 30)) {
	        throw new IllegalArgumentException("Invalid address.");
	    }
	    Contact contact = getContact(contactId);
	    contact.setAddress(address);
	}
	
	// method to get a contact by the Id if there is a contact Id
	private Contact getContact(String contactId) {
		Contact contact = contacts.get(contactId);
		if (contact == null) {
			throw new IllegalArgumentException("Contact Not Found.");
		}
		// return the contact based on Id
		return contact;
	}

}
