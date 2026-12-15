package employee_management.web.models;

import lombok.Data;

@Data
public class WeeklyPayrollSummary {

	private Integer weekId;
	private Double payout;

	public WeeklyPayrollSummary(Integer weekId, Double payout) {

		this.weekId = weekId;
		this.payout = payout;
	}

}
