package employee_management.Controllers.ScheduleControllers;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.Repository.Services.ScheduleService;
import employee_management.web.models.WeeklyScheduleSummary;
import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Repository.RepositoryInterfaces.ScheduleRepository;

@Controller
public class WeeklyLinks {

	private final ScheduleService service;

	public WeeklyLinks(ScheduleService service) {
		this.service = service;
	}

	/*
	 * Retrieves schedule records, groups them by Week ID, and generates weekly
	 * summaries containing each week's earliest and latest schedule dates.
	 *
	 * The summaries are added to the Spring MVC model for rendering in the
	 * Thymeleaf template.
	 * 
	 */
	@ModelAttribute
	public void addLinks(Model model) {

		List<ScheduleEntity> schedules = service.findAll();

		Map<Integer, List<ScheduleEntity>> grouped = schedules.stream()
				.collect(Collectors.groupingBy(ScheduleEntity::getWeekId, LinkedHashMap::new, Collectors.toList()));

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
	 * Deletes all schedule records associated with the specified Week ID.
	 *
	 * Redirects to the weekly schedule links page after deletion.
	 * 
	 */
	@PostMapping("/deleteSchedule")
	public String deleteScheduleById(@RequestParam Integer weekId) {
		service.deleteSchedulesByWeekId(weekId);
		return "redirect:/weekly_links";
	}

	/*
	 * Displays the weekly_schedule HTML file.
	 */
	@GetMapping("/weekly_links")
	public String showWeeklyLinks() {
		return "weekly_links";
	}

}
