package contactService;

public class Contact {
	private final String contactId; //final = unable to update
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		//contactId: required, not null, max 10 characters
		if (contactId == null) {
			throw new IllegalArgumentException("Contact ID cannot be null");
		}
		if (contactId.length() > 10) {
            throw new IllegalArgumentException("Contact ID cannot be longer than 10 characters");
        }
		this.contactId = contactId;
		
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
	}
	
	// Getters
	public String getContactId() { return contactId; }
	public String getFirstName() { return firstName; }
	public String getLastName() { return lastName; }
	public String getPhone() { return phone; }
	public String getAddress() { return address; }
	
	// Setters
	public void setFirstName(String firstName) {
		if (firstName == null) {
			throw new IllegalArgumentException("First name cannot be null");
		}
		if (firstName.length() > 10) {
			throw new IllegalArgumentException("First name cannot be longer than 10 characters");
		}
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		if (lastName == null) {
			throw new IllegalArgumentException ("Last name cannot be null");
		}
		if (lastName.length() > 10) {
			throw new IllegalArgumentException("Last name cannot be longer than 10 characters");
		}
		this.lastName = lastName;
	}
	
	public void setPhone(String phone) {
		if (phone == null) {
			throw new IllegalArgumentException("Phone cannot be null");
		}
		if (phone.length() !=10) {
			throw new IllegalArgumentException("Phone must be exactly 10 digits");
		}
		//verify each character is a digit
		for (char c : phone.toCharArray()) {
			if (!Character.isDigit(c)) {
				throw new IllegalArgumentException("Phone must contain only digits");
			}
		}
		this.phone = phone;
	}
	
	public void setAddress(String address) {
		if (address == null) {
			throw new IllegalArgumentException("Address cannot be null");
		}
		if (address.length() > 30) {
			throw new IllegalArgumentException("Address cannot be longer than 30 characters");
		}
		this.address = address;
	}

}
