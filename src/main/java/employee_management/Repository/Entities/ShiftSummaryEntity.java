package employee_management.Repository.Entities;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

/*
 * Represents an employee's completed shift and payroll summary
 * stored in the shift_summary database table.
 *
 * Stores employee identification, associated week, shift date,
 * clock-in and clock-out times, and calculated total payout.
 *
 * Maintains relationships with EmploymentInformation and
 * PersonalInformation to access the employee's associated records.
 */
@Data
@Entity
@Table(name = "shift_summary")
public class ShiftSummaryEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private Integer employeeId;
	private Integer weekId;
	private LocalDate date;
	private LocalTime timeIn;
	private LocalTime timeOut;
	private Double totalPayout;

	/*
	 * References the employee's employment information using the employee ID.
	 * 
	 * The relationship is read-only through this association because the employeeId
	 * field manages the corresponding database value.
	 */
	@ManyToOne
	@JoinColumn(name = "employeeId", referencedColumnName = "id", insertable = false, updatable = false)
	private EmploymentInformation employmentInformation;

	/*
	 * References the employee's personal information using the employee ID.
	 * 
	 * The relationship is read-only through this association because the employeeId
	 * field manages the corresponding database value.
	 * 
	 */
	@ManyToOne
	@JoinColumn(name = "employeeId", referencedColumnName = "id", insertable = false, updatable = false)
	private PersonalInformation personalInformation;

	public ShiftSummaryEntity() {
	};

}
