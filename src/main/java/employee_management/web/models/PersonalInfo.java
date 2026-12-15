package employee_management.web.models;

import lombok.Data;
import java.util.Date;

@Data
public class PersonalInfo {
	private String firstName;
	private String middleName;
	private String lastName;
	private Date dateOfBirth;
	private Genders gender;
	private String contactNumber;
	private String email;

}
