package employee_management.Repository.Entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

/*
 * Represents an employee's ongoing shift stored in the ongoing_shifts
 * database table.
 *
 * Stores the employee ID, scheduled date, associated week ID,
 * and recorded clock-in time.
 */
@Data
@Entity
@Table(name = "ongoing_shifts")
public class OnGoingShiftEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private Integer employeeId;
	private LocalDate date;
	private Integer weekId;
	private LocalTime timeIn;

}
