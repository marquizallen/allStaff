package employee_management.web.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PositionsOptions {

	private String id;
	private String label;
	private Positions positions;

}
