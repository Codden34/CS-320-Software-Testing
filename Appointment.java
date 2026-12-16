package appointmentservice;

import java.util.Date;

public class Appointment {
	// Here we are establishing the variables that will be used
	// to store the information for each appointment.
	private final String appointmentId;
	private final Date appointmentDate;
	private final String description;
	
	// What we are doing in this constructor is validating the 
	// information before we create and store the appointment.
	public Appointment(String appointmentId, Date appointmentDate, String description) {
		
		// here we are making sure that the appointment ID is not
		// Null and does not exceed the required 10 characters.
		if (appointmentId == null || appointmentId.length() > 10 ) {
			throw new IllegalArgumentException( "Invalid appointment ID.");
		}
		// Here we are checking that the appointment date is not 
		// null or scheduled for a date that has already passed
		if (appointmentDate == null|| appointmentDate.before(new Date())) {
			throw new IllegalArgumentException( "Invalid appointment date.");
		}
		// What we are checking here is that the description
		// is not null and does not exceed 50 characters.
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException( "Invalid appointment description.");
		}
		// Once the information has passed our validation checks,
		// we can assign the values to the appointment object.
		this.appointmentId = appointmentId;
		this.appointmentDate = new Date(appointmentDate.getTime());
		this.description = description;
	}
	// Here we are retrieving the appointment ID without allowing
	// it to be changed after the appointment has been created.
	public String getAppointmentId() {
		return appointmentId;
	}
	// Here we are returning a copy of the appointment date so
	// the original date cannot be modified outside this class.
	public Date getAppointmentDate() {
		return new Date(appointmentDate.getTime());
	}
	// Here we are retrieving the description associated
	// with the appointment.
	public String getDescription() {
		return description;
	}
}
