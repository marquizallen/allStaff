package employee_management.Controllers.MainViewControllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Simulation.DateTime.CurrentDateService;
import employee_management.Repository.Services.ScheduleService;

@Controller
public class DashboardItemsController {

	private final ScheduleService scheduleService;
	private final CurrentDateService currentDate;

	public DashboardItemsController(ScheduleService scheduleService, CurrentDateService currentDate) {
		this.scheduleService = scheduleService;
		this.currentDate = currentDate;
	}

	/*
	 * Retrieves the current date and finds the employee schedules associated with
	 * that date.
	 *
	 * Determines the highest week ID among the retrieved schedules and adds it to
	 * the model for display in the dashboard items view.
	 */
	@GetMapping("/dashboardItems")
	public String showDashboardItems(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);

		List<ScheduleEntity> schedules = scheduleService.findByDate(dateNow);

		Integer weekId = schedules.stream().map(ScheduleEntity::getWeekId).max(Integer::compareTo).orElse(null);

		model.addAttribute("weekId", weekId);

		return "dashboardItems";
	}
}