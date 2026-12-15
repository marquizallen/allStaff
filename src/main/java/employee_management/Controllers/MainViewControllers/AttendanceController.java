package employee_management.Controllers.MainViewControllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Simulation.DateTime.CurrentDateService;
import employee_management.web.Converter.PositionIdByConverter;
import employee_management.web.models.PositionsOptions;

import employee_management.Repository.Services.ScheduleService;

@Controller
public class AttendanceController {
	private final PositionIdByConverter positionConverter;

	private final ScheduleService scheduleService;
	private final CurrentDateService currentDate;

	public AttendanceController(ScheduleService scheduleService, PositionIdByConverter positionConverter,
			CurrentDateService currentDate) {
		this.scheduleService = scheduleService;
		this.positionConverter = positionConverter;
		this.currentDate = currentDate;
	}

	/*
	 * Retrieves the simulated current date and adds it to the model for display in
	 * the attendance view.
	 */
	@ModelAttribute
	public void getDateNow(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);
		model.addAttribute("currentDate", dateNow);
	}

	/*
	 * Retrieves employee schedules for the current date.
	 *
	 * Sorts scheduled employees by their shift start times and converts position
	 * identifiers into readable position labels for display.
	 *
	 * Excludes employees without assigned start and end times from the attendance
	 * schedule.
	 */
	@ModelAttribute
	public void populatePage(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);
		List<ScheduleEntity> sortedSchedule = new ArrayList<>();
		List<ScheduleEntity> schedules = scheduleService.findByDate(dateNow);

		// Sorts the list by Employee's start time from earliest to latest.
		sortedSchedule.sort(Comparator.nullsFirst(
				Comparator.comparing(ScheduleEntity::getStartTime, Comparator.nullsFirst(Comparator.naturalOrder()))));

		for (ScheduleEntity schedule : schedules) {

			String positionId = schedule.getEmploymentInformation().getPosition();
			PositionsOptions position = positionConverter.convert(positionId);

			if (schedule.getStartTime() != null && schedule.getEndTime() != null) {
				sortedSchedule.add(schedule);
				schedule.getEmploymentInformation().setPosition(position.getLabel());
			}
			model.addAttribute("schedules", sortedSchedule);
		}

	}

	/*
	 * Displays the employee attendance page.
	 */
	@GetMapping("/attendance")
	public String showAttendance() {
		return "attendance";
	}

}
