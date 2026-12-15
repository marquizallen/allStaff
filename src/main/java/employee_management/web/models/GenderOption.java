package employee_management.web.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GenderOption {

	private String id;
	private String label;
	private Genders gender;

}
