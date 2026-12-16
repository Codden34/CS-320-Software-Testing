package appointmentservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentTest {
	// Here we are going to establish a future date that we can use
	// throughout our tests without relying on a specific calendar date.
	private Date futureDate() {
		return new Date(System.currentTimeMillis() + 86400000L);
	}
	// What we are doing here is establishing a past date
	// to verify that our appointment validation works correctly.
	private Date pastDate() {
		return new Date(System.currentTimeMillis() - 86400000L);
	}
	// Here we are testing whether we can create an appointment
	// when all the information meets our requirements.
	@Test
	public void testValidAppointment() {
		Date date = futureDate();
		
		Appointment appointment = new Appointment( "A001", date, "Medical appointment");
		
		assertEquals("A001", appointment.getAppointmentId());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals("Medical appointment", appointment.getDescription());
	}
	// What we are checking here is whether an appointment ID
	// containing nine characters is accepted.
	@Test
	public void testAppointmentIdNineCharacters() {
		Appointment appointment = new Appointment(
				"123456789", futureDate(), "Medical appointment");
		assertEquals("123456789", appointment.getAppointmentId());
	}
	// Here we are making sure that an appointment cannot
	// be created without an appointment ID
	@Test
	public void testNullAppointmentId() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, futureDate(), "Medical appointment");
		});
	}
	// Now we are making sure that an appointment ID
	// exceeding 10 characters is rejected.
	@Test
	public void testAppointmentIdToolLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345678901", futureDate(), "Medical appointment");
		});
	}
	// Here we are checking that an appointment cannot
	// be created without a scheduled date.
	@Test
	public void testNullAppointmentDate() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("A001", null, "Medical appointment");
		});
	}
	// What we are testing here is whether our application
	// prevents appointment from being scheduled in the past.
	@Test
	public void testPastAppointmentDate() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("A001", pastDate(), "Medical appointment");
		});
	}
	// Here we ar going to verifying that an appointment scheduled
	// for a future date is accepted.
	@Test
	public void testFutureAppointmentDate() {
		Date date = futureDate();
		Appointment appointment = new Appointment("A001", date, "Medical appointment");
		assertEquals(date, appointment.getAppointmentDate());
	}
	// Here we are now going to make sure that an appointment cannot
	// be created without description.
	@Test
	public void testNullDescription() {
		assertThrows(IllegalArgumentException.class,() -> {
			new Appointment("A001", futureDate(), null);
		});
	}
	// Now we are going to test a description containing 49
	// characters to verify thath it is within our requirements.
	@Test
	public void testDescriptionFortyNineCharacters() {
		String description = "A".repeat(49);
		Appointment appointment = new Appointment("A001", futureDate(), description);
		assertEquals(description, appointment.getDescription());
	}
	// Here we are going to verify that modifying the original date
	// does not change the date stored within our appointment.
	@Test
	public void testOriginalDateProtection() {
		Date date = futureDate();
		long originalTime = date.getTime();
		Appointment appointment = new Appointment("A001", date, "Medical appointment");
		date.setTime(0);
		assertEquals(originalTime, appointment.getAppointmentDate().getTime());
	}
	// What we are checking now is if retrieving and modifying
	// a copy of the date does not affect our original appointment.
	@Test
	public void testRetrevedDateProtection() {
		Date date = futureDate();
		Appointment appointment = new Appointment("A001", date, "Medical appointment");
		Date retrieveDate = appointment.getAppointmentDate();
		retrieveDate.setTime(0);
		assertEquals(date, appointment.getAppointmentDate());
	}
	// Here we are going to test the maximum character limit
	// of 10 characters to make sure the appointment ID is accepted.
	@Test
	public void testAppointmentIdTenCharacters() {
		Appointment appointment = new Appointment("1234567890", futureDate(), "Medical appointment");
		assertEquals("1234567890", appointment.getAppointmentId());
	}
	// Now we are going to test whether a description
	// containing the maximum of 50 characters is accepted.
	@Test
	public void testDescroptionFiftyCharacters() {
		String description = "A".repeat(50);
		Appointment appointment = new Appointment("A001", futureDate(), description);
		assertEquals(description, appointment.getDescription());
	}
	// Here is were we make sure that the description exceeding
	// our maximum limit of 50 characters is rejected.
	@Test
	public void testDescriptionTooLong() {
		String description = "A".repeat(51);
		assertThrows(IllegalArgumentException.class,() -> {
			new Appointment("A001", futureDate(), description);
		});
	}
}
