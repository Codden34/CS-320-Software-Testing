package appointmentservice;

import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
	// Here we are establishing a HashMap that will allow us
	// to store each appointment using its unique appointment ID.
	private final Map<String, Appointment> appointments = new HashMap<>();
	
	// What we are doing in this method is adding a new appointment
	// while making sure that the appointment ID does not already exist.
	public void addAppointment(Appointment appointment) {
		
		// We are going to make sure that the appointment is not null
		// before attempting to store it within out HashMap.
		if (appointment == null) {
			throw new IllegalArgumentException("Invalid appointment.");
		}
		// Here we are checking whether the appointment ID already
		// exists to prevent duplicate appointments from being added.
		if (appointments.containsKey(appointment.getAppointmentId())) {
			throw new IllegalArgumentException("Appointment ID already exists.");
		}
		// Once the appointment has passed out validation checks,
		// we can add it to our collection of appointments.
		appointments.put(appointment.getAppointmentId(), appointment);
	}
	// Here we are deleting an appointment by using its unique ID.
	public void deleteAppointment(String appointmentId) {
		
		// What we are checking here is whether the appointment
		// exists before we attempt to remove it from our HashMap.
		if (appointmentId == null || !appointments.containsKey(appointmentId)) {
			throw new IllegalArgumentException ("appointment ID does not exist.");
		}
		// Once we have verified that the appointment exists,
		// we can remove it from our collection.
		appointments.remove(appointmentId);
		}
		// We re now going retrieving an appointment by its unique ID,
		// which will also allow us to verify our service through JUnit.
		public Appointment getAppointment(String appointmentId) {
			return appointments.get(appointmentId);
		}
	}
