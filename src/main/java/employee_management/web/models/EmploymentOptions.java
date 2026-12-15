package employee_management.web.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmploymentOptions {

	private String id;
	private String label;
	private EmploymentType employmentType;

}
