package employee_management.Repository.Entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;

/*
 * Represents an employee's personal information stored in the
 * personal_info database table.
 *
 * Stores identifying and contact information, including the employee's
 * name, gender, date of birth, phone number, and email address.
 */
@Data
@Entity
@Table(name = "personal_info")
public class PersonalInformation {

	@Id
	private int id;

	private String firstName;
	private String middleInitial;
	private String lastName;
	private String gender;
	private LocalDate dateOfBirth;
	private String contact;
	private String email;

	public PersonalInformation() {
	}

}
