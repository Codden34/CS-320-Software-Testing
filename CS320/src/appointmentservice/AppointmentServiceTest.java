package appointmentservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.Date;

public class AppointmentServiceTest {
	private AppointmentService service; 
		
		// Here we are establishing a new appointment service before
		// each test so that our tests do not interfere with one another.
		@BeforeEach
		public void setUp() {
			service = new AppointmentService();
		}
		// Here we are establishing a future date that we can use
		// throughout our appointment service tests.
		private Date futureDate() {
			return new Date(System.currentTimeMillis() + 86400000L);
		}
		// What we are testing here is whether we can successfully
		// add and retrieve an appointment using its unique ID.
		@Test
		public void testAddAppointment() {
			Appointment appointment = new Appointment("A001", futureDate(), "Medical appointment");
			service.addAppointment(appointment);
			assertEquals(appointment, service.getAppointment("A001"));
		}
		// Here we are making sure that multiple appointments can
		// be stored as long as each appointment has a unique ID.
		@Test
		public void testAddMultipleAppointments() {
			Appointment firstAppointment = new Appointment("A001", futureDate(), "Medical appointment");
			Appointment secondAppointment = new Appointment("A002", futureDate(), "Medical appointment");
			service.addAppointment(firstAppointment);
			service.addAppointment(secondAppointment);
			assertEquals(firstAppointment, service.getAppointment("A001"));
			assertEquals(secondAppointment, service.getAppointment("A002"));
		}
		// What we are checking here is that two appointments
		// cannot be added using the same appointment ID.
		@Test
		public void testDuplicateAppointmentId() {
			Appointment  firstAppointment = new Appointment("A001", futureDate(), "Medical appointment");
			Appointment secondAppointment = new Appointment("A001", futureDate(), "Medical appointment");
			service.addAppointment(firstAppointment);
			assertThrows(IllegalArgumentException.class, () -> { service.addAppointment(secondAppointment);
			});
			// We also need to make sure that the original 
			// appointment was not replaced by the duplicate.
			assertEquals(firstAppointment, service.getAppointment("A001"));
		}
		// Here we are verifying that an existing appointment
		// can be deleted by using its unique appointment ID.
		@Test
		public void testDeleteAppointment() {
			Appointment appointment = new Appointment( "A001", futureDate(), "Medical appointment");
			service.addAppointment(appointment);
			service.deleteAppointment("A001");
			assertNull(service.getAppointment("A001"));
		}
		// What we are testing here is whether deleting one
		// appointment affects any of our other stored appointments.
		@Test
		public void testDeleteOneOfMultipleAppointments() {
			Appointment firstAppointment = new Appointment("A001", futureDate(), "Medical appointment");
			Appointment secondAppointment = new Appointment("A002", futureDate(), "Vehicle maintenance");
			service.addAppointment(firstAppointment);
			service.addAppointment(secondAppointment);
			service.deleteAppointment("A001");
			assertNull(service.getAppointment("A001"));
			assertEquals(secondAppointment, service.getAppointment("A002"));
		}
		// Here we are making sure that our service can handle
		// an appointment ID that does not exist in our collection.
		@Test
		public void testDeleteNonexistentAppointment() {
			assertThrows(IllegalArgumentException.class, () -> {
				service.deleteAppointment("A999");
			});
		}
		// Now we are going to verify that our service does not
		// allow an appointment to be deleted using a null ID.
		@Test
		public void testDeleteNullAppointmentId() {
			assertThrows(IllegalArgumentException.class, () -> {
				service.deleteAppointment(null);
			});
		}
		// What we are checking here is whether an appointment ID
		// can be reused after the original appointment is deleted.
		@Test
		public void testReuseDeletedAppointmentId() {
			Appointment firstAppointment = new Appointment("A001", futureDate(), "Medical appointment");
			service.addAppointment(firstAppointment);
			service.deleteAppointment("A001");
			Appointment secondAppointment = new Appointment("A001", futureDate(), "Project meeting");
			service.addAppointment(secondAppointment);
			assertEquals(secondAppointment, service.getAppointment("A001"));
		}
		// Here we are making sure that retrieving an appointment
		// that does not exist within our collection returns null.
		@Test
		public void testGetNonexistentAppointment() {
			assertNull(service.getAppointment("A999"));
		}
		// Here we are ming sure all null appointment
		// cannot be added to our collection of appointments.
		@Test
		public void testAddNullAppointment() {
			assertThrows(IllegalArgumentException.class, () -> {
				service.addAppointment(null);
			});
		}
	}

