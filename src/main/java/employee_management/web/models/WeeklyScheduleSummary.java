package employee_management.web.models;

import lombok.Data;
import java.time.LocalDate;

@Data
public class WeeklyScheduleSummary {

	private Integer weekId;
	private LocalDate startDate;
	private LocalDate endDate;

	public WeeklyScheduleSummary(Integer weekId, LocalDate startDate, LocalDate endDate) {

		this.weekId = weekId;
		this.startDate = startDate;
		this.endDate = endDate;

	}

}
