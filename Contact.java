package contactservice;

public class Contact {

	// each contact has a unique ID that cannot be changed.
	private final String contactId;
	
	// The contact information that can be updated.
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// This creates a contact after validating all the required information.
	public Contact(String contactId, String firstName, String lastName,
			String phone, String address) {
		
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Contact ID must be 10 characters or less.");
		}
		this.contactId = contactId;
		
		// We will use the setters to apply the same validation during creation and updates.
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
	}
	// The contact ID is read-only after creation.
	public String getContactId() {
		return contactId;
	}
	// Returns the contact's first name
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be 10  characters or less.");
		}
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	// Updates the last name after validating the input.
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be 10  characters or less.");
		}
		this.lastName = lastName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		if (phone == null || !phone.matches("[0-9]{10}")) {
			throw new IllegalArgumentException("Phone must contain  exactly 10 digits.");
		}
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address must be 30 characters or less.");
		}
		this.address = address;
	}
}