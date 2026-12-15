package employee_management.Repository.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Data;

/*
 * Represents an employee's employment information stored in the
 * employment_info database table.
 *
 * Stores department, position, employment type, and hourly rate details.
 * Maintains a one-to-one relationship with PersonalInformation
 * through the shared employee ID.
 */

@Data
@Entity
@Table(name = "employment_info")
public class EmploymentInformation {

	@Id
	private Integer id;

	private String department;
	private String position;
	private String employmentType;
	private double hourlyRate;

	/*
	 * 
	 * 
	 * References the employee's personal information using the shared ID. The
	 * relationship is read-only through this association because the ID column is
	 * not insertable or updatable through this mapping.
	 */

	@OneToOne
	@JoinColumn(name = "id", referencedColumnName = "id", insertable = false, updatable = false)
	private PersonalInformation personalInformation;

	public EmploymentInformation() {
	}

}
