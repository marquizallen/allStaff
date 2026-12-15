package employee_management.Controllers.PayrollControllers;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import employee_management.web.models.WeeklyPayrollSummary;
import employee_management.web.models.WeeklyScheduleSummary;
import employee_management.Repository.Entities.ShiftSummaryEntity;

import employee_management.Repository.Services.ScheduleService;

@Controller
public class PayrollPortalController {

	private final ScheduleService scheduleService;

	public PayrollPortalController(ScheduleService scheduleService) {
		this.scheduleService = scheduleService;
	}

	/*
	 * Retrieves and organizes employee schedule records by their assigned week ID.
	 *
	 * Generates weekly payroll summaries using the lowest recorded payout for each
	 * week and creates weekly schedule summaries containing the corresponding start
	 * and end dates.
	 *
	 * Adds both summary lists to the model for display in the payroll portal.
	 */
	@ModelAttribute
	public void addLinks(Model model) {
		List<ShiftSummaryEntity> shiftSummaries = scheduleService.getShiftSummary();
		Map<Integer, List<ShiftSummaryEntity>> grouped = shiftSummaries.stream()
				.collect(Collectors.groupingBy(ShiftSummaryEntity::getWeekId, LinkedHashMap::new, Collectors.toList()));
		List<WeeklyPayrollSummary> weeklyPaySummary = grouped.entrySet().stream().map(entry -> {
			Integer weekId = entry.getKey();
			Double payout = entry.getValue().stream().map(shiftSummary -> shiftSummary.getTotalPayout())
					.min(Double::compareTo).orElse(null);

			return new WeeklyPayrollSummary(weekId, payout);

		}).toList();

		model.addAttribute("weeklyPaySummary", weeklyPaySummary);

		List<WeeklyScheduleSummary> weeklySummaries = grouped.entrySet().stream().map(entry -> {

			Integer weekId = entry.getKey();

			LocalDate startDate = entry.getValue().stream().map(schedule -> schedule.getDate())
					.min(LocalDate::compareTo).orElse(null);

			LocalDate endDate = entry.getValue().stream().map(schedule -> schedule.getDate()).max(LocalDate::compareTo)
					.orElse(null);

			return new WeeklyScheduleSummary(weekId, startDate, endDate);
		}).toList();

		model.addAttribute("weeklySummaries", weeklySummaries);
	}

	/*
	 * Displays the payroll portal containing weekly payroll and schedule summaries.
	 */
	@GetMapping("/payroll_portal")
	public String showPayrollPortal() {
		return "payrollPortal";

	}

}
