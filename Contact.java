// Steven Davis
// September 18, 2025
// CS 320


public class Contact {
	// Initialize variables identifiers
	private final String contactId; 
	private String firstName; 
	private String lastName; 
	private String phone;
	private String address;
	
	 
	// use constructor to initialize variables
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		
		// Validate the variables fields
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid ID");
		}
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
			throw new IllegalArgumentException("Invalid Phone Number");
		}
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid addrees");
		}
		// Assign values to the variables
		this.contactId = contactId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
		//getter for contact Id No setter since unique
		public String getContactId() {
			return contactId;
		}
		// getters and setters for other variables
		//first name, last name, phone, and address
		// also check inputs are correct nothing is null and greater than required length
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			if (firstName == null || firstName.length() > 10) {
				throw new IllegalArgumentException("Invalid First Name Please Try again");
			}
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			if (lastName == null || lastName.length() > 10) {
				throw new IllegalArgumentException("Invalid Last Name Please Try again");
			}
			this.lastName = lastName;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
				throw new IllegalArgumentException("Invalid Phone Number Please Try again");
			}
			this.phone = phone;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			if (address == null || address.length() > 30) {
				throw new IllegalArgumentException("Invalid Address Please Try again");
			}
			this.address = address;
		}

}
