package employee_management.Controllers.MainViewControllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Comparator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import employee_management.Repository.Entities.ScheduleEntity;

import employee_management.Repository.Services.ScheduleService;
import employee_management.Simulation.DateTime.CurrentDateService;

import employee_management.web.Converter.PositionIdByConverter;

@Controller
public class TodaysShiftController {

	private final ScheduleService scheduleService;
	private final CurrentDateService currentDate;
	private final PositionIdByConverter positionConverter;

	public TodaysShiftController(ScheduleService scheduleService, CurrentDateService currentDate,
			PositionIdByConverter positionConverter) {

		this.scheduleService = scheduleService;
		this.currentDate = currentDate;
		this.positionConverter = positionConverter;

	}

	/*
	 * Retrieves the current application date and adds it to the model for display
	 * in the current shift view.
	 */
	@ModelAttribute
	public void getDateNow(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);
		model.addAttribute("currentDate", dateNow);
	}

	/*
	 * Retrieves employee schedules for the current application date.
	 *
	 * Sorts the schedules by shift start time, from earliest to latest, and adds
	 * the organized schedule list to the model for display.
	 */
	@ModelAttribute
	public void populatePage(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);
		List<ScheduleEntity> schedules = scheduleService.findByDate(dateNow);

		for (ScheduleEntity schedule : schedules) {
			String positionId = schedule.getEmploymentInformation().getPosition();
			String convertedPosition = positionConverter.convert(positionId).getLabel();

			schedule.getEmploymentInformation().setPosition(convertedPosition);
		}

		schedules.sort(Comparator.nullsFirst(
				Comparator.comparing(ScheduleEntity::getStartTime, Comparator.nullsFirst(Comparator.naturalOrder()))));

		model.addAttribute("schedules", schedules);

	}

	/*
	 * Displays the simulated current day's employee shift schedule.
	 */
	@GetMapping("/currentShift")
	public String showCurrentShifts() {
		return "todaysShift";

	}

}
