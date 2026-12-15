package employee_management.web.models;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TimeSelection {
	private LocalTime value;
	private String label;
}
