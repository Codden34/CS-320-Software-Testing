package contactservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

	public class ContactTest {
		@Test
		void testJUnitSetup() {
			assertEquals(2, 1 + 1);
		}
		// This will test whether a contact is created with valid information.
		@Test
		void testValidContact() {
			Contact contact = new Contact(
					"C001",
					"John",
					"Smith",
					"1234567890",
					"123 Main Street"
				);
				assertNotNull(contact);
				assertEquals("C001", contact.getContactId());
				assertEquals("John", contact.getFirstName());
				assertEquals("Smith", contact.getLastName());
				assertEquals("1234567890", contact.getPhone());
				assertEquals("123 Main Street", contact.getAddress());
		}
		// This checks that a contact ID cannot be null.
		@Test
		void testContactIdNull() {
			assertThrows(IllegalArgumentException.class, () -> {
				new Contact(null, "John", "Smith", "1234567890", "123 Main Street");
			});
		}
		// This checks that a contact ID cannot exceed 10 characters.
		@Test
		void testContactIdToolLong() {
			assertThrows(IllegalArgumentException.class, () -> {
				new Contact("12345678901", "John", "Smith", "1234567890", "123 Main Street");
			});
		}
		// This checks the first name cannot be null
		@Test
		void testFirstNameNull() {
			assertThrows(IllegalArgumentException.class, () -> {
				new Contact("C001", null, "Smith", "1234567890", "123 Main Street");
			});
		}
		// This checks that the first name cannot exceed 10 characters.
		@Test
		void testFirstNameToolLong() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "Christopher", "Smith", "1234567890", "123 Main Street");
			});
		}
		// This checks that the last name cannot exceed 10 characters.
		@Test
		void testLastNameToolLong() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "John", null, "1234567890", "123 Main Street");
			});
		}
		// This checks that the phone number cannot be shorter then 10 digits.
		@Test
		void testPhoneToolShort() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "Christopher", "Smith", "123456789", "123 Main Street");
			});
		}
		// This checks that the phone number cannot exceed 10 digits.
		@Test
		void testPhoneToolLong() {
				assertThrows(IllegalArgumentException.class, () -> {
						new Contact("C001", "Christopher", "Smith", "12345678901", "123 Main Street");
			});
		}
		// This checks that the phone number cannot have letters.
		@Test
		void testPhoneContainsLetters() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "Christopher", "Smith", "12345ABCDE", "123 Main Street");
			});
		}
		// This checks that the address cannot be null
		@Test
		void testAddressNull() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "Christopher", "Smith", "1234567890", null);
			});
		}
		// This checks that the address cannot exceed 30 characters.
		@Test
		void testAddressToolLong() {
				assertThrows(IllegalArgumentException.class, () -> {
					new Contact("C001", "Christopher", "Smith", "1234567890", 
							"12345678910111213454787845454454515154545 Main Street ");
			});
		}
		// This checks that the first name can be updated
		@Test
		void testUpdateFirstName() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			contact.setFirstName("James");
			assertEquals("James", contact.getFirstName());
		}
		// This checks that the last name can be updated
		@Test
		void testUpdateLastName() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			contact.setLastName("Johnson");
			assertEquals("Johnson", contact.getLastName());
		}
		// This checks that phone number can be updated.
		@Test
		void testUpdatePhone() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			contact.setPhone("6124448999");
			assertEquals("6124448999", contact.getPhone());
		}
		// This checks that the address can be updated
		@Test
		void testUpdateAddress() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			contact.setAddress("1422 France Dr");
			assertEquals("1422 France Dr", contact.getAddress());
		}
		// This checks invalid first name cannot be saved during an update
		@Test
		void testUpdateFirstNameTooLong() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName("christopher");
		});
		assertEquals("John", contact.getFirstName());
		}
		// This checks invalid last name cannot be saved during an update
		@Test
		void testUpdateLastNameTooLong() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName("Montgomerys");
		});
		assertEquals("Smith", contact.getLastName());
		}
		// This checks invalid phone number cannot be saved during an update
		@Test
		void testUpdatePhoneInvalid() {
				Contact contact =
					new Contact("C001", "John", "Smith", "1234567890", "123 Main Street");
			
			assertThrows(IllegalArgumentException.class, () -> {
			contact.setPhone("12345ABCDE");
		});
		assertEquals("1234567890", contact.getPhone());
	}
		// Checks that an invalid address cannot be saved.
		@Test
		void testUpdateAddressTooLong() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertThrows(IllegalArgumentException.class, () -> {
		        contact.setAddress("1234567890123456789012345678901");
		    });

		    assertEquals("123 Main Street", contact.getAddress());
		}
		// Checks that the first name cannot be updated to null.
		@Test
		void testUpdateFirstNameNull() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertThrows(IllegalArgumentException.class,
		        () -> contact.setFirstName(null));

		    assertEquals("John", contact.getFirstName());
		}

		// Checks that the last name cannot be updated to null.
		@Test
		void testUpdateLastNameNull() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertThrows(IllegalArgumentException.class,
		        () -> contact.setLastName(null));

		    assertEquals("Smith", contact.getLastName());
		}

		// Checks that the phone cannot be updated to null.
		@Test
		void testUpdatePhoneNull() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertThrows(IllegalArgumentException.class,
		        () -> contact.setPhone(null));

		    assertEquals("1234567890", contact.getPhone());
		}

		// Checks that the address cannot be updated to null.
		@Test
		void testUpdateAddressNull() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertThrows(IllegalArgumentException.class,
		        () -> contact.setAddress(null));

		    assertEquals("123 Main Street", contact.getAddress());
		}
		// Checks that a 10-character contact ID is valid.
		@Test
		void testContactIdMaxLength() {
		    Contact contact = new Contact(
		        "1234567890", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    assertEquals("1234567890", contact.getContactId());
		}

		// Checks that updating contact information does not change its ID.
		@Test
		void testContactIdUnchanged() {
		    Contact contact = new Contact(
		        "C001", "John", "Smith",
		        "1234567890", "123 Main Street"
		    );

		    contact.setFirstName("James");
		    contact.setLastName("Johnson");

		    assertEquals("C001", contact.getContactId());
		}
}
	