package employee_management.web.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MonthOption {
	private final int id;
	private final String label;
	private Months month;

}
