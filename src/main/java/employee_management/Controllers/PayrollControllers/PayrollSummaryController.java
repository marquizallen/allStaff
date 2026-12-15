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
import org.springframework.web.bind.annotation.PathVariable;

import employee_management.Repository.Entities.ShiftSummaryEntity;
import employee_management.Repository.Services.ScheduleService;

@Controller
public class PayrollSummaryController {
	private final ScheduleService scheduleService;

	public PayrollSummaryController(ScheduleService scheduleService) {
		this.scheduleService = scheduleService;

	}

	/*
	 * Retrieves employee shift summary records and organizes payroll data by week
	 * ID and scheduled date.
	 *
	 * Also groups shift summary records by employee ID to organize individual
	 * employee paystub information.
	 *
	 * Adds both grouped collections to the model for display in the payroll views.
	 */
	@ModelAttribute
	public void populatePage(Model model) {

		List<ShiftSummaryEntity> shiftSummaries = scheduleService.getShiftSummary();

		Map<Integer, Map<LocalDate, List<ShiftSummaryEntity>>> payrollByWeekId = shiftSummaries.stream()
				.collect(Collectors.groupingBy(ShiftSummaryEntity::getWeekId, LinkedHashMap::new,
						Collectors.groupingBy(ShiftSummaryEntity::getDate, LinkedHashMap::new, Collectors.toList())));

		model.addAttribute("payrollByWeekId", payrollByWeekId);

		Map<Integer, List<ShiftSummaryEntity>> paystubByUser = shiftSummaries.stream().collect(
				Collectors.groupingBy(ShiftSummaryEntity::getEmployeeId, LinkedHashMap::new, Collectors.toList()));

		model.addAttribute("paystubByUser", paystubByUser);

	}

	/*
	 * Retrieves payroll records associated with a specific week ID.
	 *
	 * Groups the retrieved shift summary records by employee ID to organize
	 * individual employee payroll information for the selected week.
	 *
	 * Adds the week ID and grouped payroll records to the model for display in the
	 * weekly payroll view.
	 */
	@GetMapping("/payrollSummary/{weekId}")
	public String showPayrollSummary(@PathVariable Integer weekId, Model model) {

		List<ShiftSummaryEntity> shiftSummaries = scheduleService.getByWeekId(weekId);

		Map<Integer, List<ShiftSummaryEntity>> payrollByEmployee = shiftSummaries.stream().collect(
				Collectors.groupingBy(ShiftSummaryEntity::getEmployeeId, LinkedHashMap::new, Collectors.toList()));

		model.addAttribute("weekId", weekId);
		model.addAttribute("payrollByEmployee", payrollByEmployee);

		return "weeklyPayroll";
	}

}
