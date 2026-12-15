package employee_management.Repository.Entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;

import lombok.Data;

/*
 * Represents an inactive employee record stored in the inactive_employees
 * database table.
 *
 * Stores the employee's previous employment details and deactivation date.
 * Maintains relationships with PersonalInformation and EmploymentInformation
 * to access the employee's associated records.
 */

@Data
@Entity
@Table(name = "inactive_employees")
public class InactiveUserEntity {

	@Id
	private Integer id;

	private String lastDepartment;
	private String lastPosition;
	private String lastEmployment;
	private LocalDate dateDeactivated;

	/*
	 * References the employee's personal information using the shared employee ID.
	 * The ID column is not insertable or updatable through this relationship.
	 */
	@OneToOne
	@JoinColumn(name = "id", referencedColumnName = "id", insertable = false, updatable = false)
	private PersonalInformation personalInformation;

	/*
	 * References the employee's employment information using the employee ID. The
	 * relationship is read-only through this association.
	 */
	@OneToOne
	@JoinColumn(name = "id", referencedColumnName = "employee_id", insertable = false, updatable = false)
	private EmploymentInformation employmentInfo;

	public InactiveUserEntity() {
	}

}
