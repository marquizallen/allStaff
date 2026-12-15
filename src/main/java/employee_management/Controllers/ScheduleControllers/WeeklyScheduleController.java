package employee_management.Controllers.ScheduleControllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import employee_management.web.Converter.DepartmentByIdConverter;
import employee_management.web.Converter.PositionIdByConverter;
import employee_management.web.Converter.TimeConverter;
import employee_management.web.models.DepartmentOptions;
import employee_management.web.models.PositionsOptions;
import employee_management.web.models.TimeSelection;

import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Repository.Services.ScheduleService;

@Controller
public class WeeklyScheduleController {
	private final DepartmentByIdConverter departmentConverter;
	private final PositionIdByConverter positionConverter;

	private final ScheduleService scheduleService;
	private final TimeConverter timeConverter;

	public WeeklyScheduleController(ScheduleService scheduleService, TimeConverter timeConverter,
			DepartmentByIdConverter departmentConverter, PositionIdByConverter positionConverter) {
		this.scheduleService = scheduleService;
		this.timeConverter = timeConverter;
		this.departmentConverter = departmentConverter;
		this.positionConverter = positionConverter;
	}

	/*
	 * Retrieves and displays the weekly schedule based on the designated Week ID.
	 * 
	 * Uses a custom Spring Converter (TimeConverter.java) to convert LocalTime
	 * objects into predefined TimeSelection objects, allowing schedule times to be
	 * consistently displayed in a user-friendly 12-hour format.
	 */
	@ModelAttribute
	public void showDates(Model model) {

		List<ScheduleEntity> schedules = scheduleService.findAll();
		List<String> startLabels = new ArrayList<>();
		List<String> endLabels = new ArrayList<>();

		for (ScheduleEntity schedule : schedules) {
			int weekId = schedule.getWeekId();

			if (schedule.getStartTime() == null || schedule.getEndTime() == null) {

				continue;
			}

			TimeSelection startTime = timeConverter.convert(schedule.getStartTime());
			TimeSelection endTime = timeConverter.convert(schedule.getEndTime());

			schedule.setStartTime(startTime.getValue());
			schedule.setEndTime(endTime.getValue());

			startLabels.add(startTime.getLabel());
			endLabels.add(endTime.getLabel());

			Map<LocalDate, List<ScheduleEntity>> schedulesByDate = schedules.stream()
					.collect(Collectors.groupingBy(ScheduleEntity::getDate, LinkedHashMap::new, Collectors.toList()));
			model.addAttribute("schedulesByDate", schedulesByDate);
			List<ScheduleEntity> schedulesByWeekId = scheduleService.getWeeklyByWeekId(weekId);
			List<Integer> userIds = schedulesByWeekId.stream().map(ScheduleEntity::getEmployeeId).toList();
			model.addAttribute("userIds", userIds);

		}
		model.addAttribute("schedules", schedules);
		model.addAttribute("startLabels", startLabels);
		model.addAttribute("endLabels", endLabels);

	}

	/*
	 * Retrieves schedule records and extracts the associated employee department
	 * and position information.
	 * 
	 * Uses custom converter (DepartmentConverter.java & PositionConverter.java) to
	 * translate department and position identifiers into human-redable labels,
	 * storing the results in separate HashMaps.
	 * 
	 * Adds both maps to the Spring MVC model for dynamic rendering in Thymeleaf.
	 * 
	 */
	@ModelAttribute
	public void convertEmployeeInfo(Model model) {

		List<ScheduleEntity> schedules = scheduleService.findAll();
		Map<String, String> departmentNames = new HashMap<>();
		Map<String, String> positionNames = new HashMap<>();

		for (ScheduleEntity schedule : schedules) {

			if (schedule.getEmploymentInformation() == null) {
				continue;
			}

			String departmentId = schedule.getEmploymentInformation().getDepartment();
			DepartmentOptions department = departmentConverter.convert(departmentId);

			if (department != null) {
				departmentNames.put(departmentId, department.getLabel());
			}

			String positionId = schedule.getEmploymentInformation().getPosition();
			PositionsOptions positions = positionConverter.convert(positionId);

			if (positions != null) {
				positionNames.put(positionId, positions.getLabel()

				);
			}
		}

		model.addAttribute("departmentNames", departmentNames);
		model.addAttribute("positionNames", positionNames);
	}

	/*
	 * 
	 * Retrieves schedule records for the specified Week ID and groups them by date.
	 * 
	 * Passes the grouped schedules and Week ID to the Thymeleaf view for rendering.
	 * 
	 */
	@GetMapping("/weeklySchedule/{weekId}")
	public String showWeeklySchedule(@PathVariable Integer weekId, Model model) {

		List<ScheduleEntity> schedules = scheduleService.getWeeklyByWeekId(weekId);

		Map<LocalDate, List<ScheduleEntity>> schedulesByDate = schedules.stream()
				.collect(Collectors.groupingBy(ScheduleEntity::getDate, LinkedHashMap::new, Collectors.toList()));

		model.addAttribute("schedulesByDate", schedulesByDate);
		model.addAttribute("weekId", weekId);

		return "weeklySchedules";
	}

}
