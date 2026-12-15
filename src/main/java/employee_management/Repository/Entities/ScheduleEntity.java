package employee_management.Repository.Entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

/*
 * Represents an employee's scheduled shift stored in the schedule database table.
 *
 * Stores the scheduled date, shift start and end times, employee ID,
 * and associated week ID.
 *
 * Maintains relationships with PersonalInformation and EmploymentInformation
 * to access the employee's corresponding records.
 */
@Data
@Entity
@Table(name = "schedule")
public class ScheduleEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long scheduleId;

	private LocalDate date;
	private LocalTime startTime;
	private LocalTime endTime;

	@Column(name = "employee_id")
	private int employeeId;
	private int weekId;

	/*
	 * References the employee's employment information using the employee ID. The
	 * relationship is read-only through this association because the employee_id
	 * column is managed by the employeeId field.
	 */
	@ManyToOne
	@JoinColumn(name = "employee_id", referencedColumnName = "id", insertable = false, updatable = false)
	private EmploymentInformation employmentInformation;

	/*
	 * References the employee's personal information using the employee ID. The
	 * relationship is read-only through this association because the employee_id
	 * column is managed by the employeeId field.
	 */
	@ManyToOne
	@JoinColumn(name = "employee_id", referencedColumnName = "id", insertable = false, updatable = false)
	private PersonalInformation personalInformation;

	/*
	 * Formats the shift times into a readable 12-hour time format.
	 * 
	 * Returns an empty string when no time is assigned.
	 */
	public String getFormattedStartTime() {
		return startTime == null ? "" : startTime.format(DateTimeFormatter.ofPattern("hh:mm a"));
	}

	public String getFormattedEndTime() {
		return endTime == null ? "" : endTime.format(DateTimeFormatter.ofPattern("hh:mm a"));
	}

	public ScheduleEntity() {
	}

}
