package employee_management.Simulation.DateTime;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.web.models.MonthOption;
import employee_management.web.models.Months;
import employee_management.web.models.TimeSelection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class DateTimeSimulationController {
	private final CurrentDateService dateService;
	private final CurrentTimeService timeService;

	public DateTimeSimulationController(CurrentTimeRepoInterface currentTimeRepo, CurrentDateService dateService,
			CurrentTimeService timeService) {
		this.dateService = dateService;
		this.timeService = timeService;
	}

	/*
	 * Populates the Spring MVC model with predefined month options.
	 *
	 * Each option contains a numerical month value, its display name, and its
	 * corresponding Months enum value for use in the view.
	 */
	@ModelAttribute
	public void addMonthsToModel(Model model) {
		List<MonthOption> monthOptions = Arrays.asList(new MonthOption(1, "January", Months.JANUARY),
				new MonthOption(2, "February", Months.FEBRUARY), new MonthOption(3, "March", Months.MARCH),
				new MonthOption(4, "April", Months.APRIL), new MonthOption(5, "May", Months.MAY),
				new MonthOption(6, "June", Months.JUNE), new MonthOption(7, "July", Months.JULY),
				new MonthOption(8, "August", Months.AUGUST), new MonthOption(9, "September", Months.SEPTEMBER),
				new MonthOption(10, "October", Months.OCTOBER), new MonthOption(11, "November", Months.NOVEMBER),
				new MonthOption(12, "DECEMBER", Months.DECEMBER)

		);

		model.addAttribute("months", monthOptions);
	}

	/*
	 * Populates the Spring MVC model with predefined time selections.
	 *
	 * Provides selectable time values and their corresponding display labels for
	 * the date and time simulation interface.
	 */
	@ModelAttribute
	public void addTimeToModel(Model model) {
		List<TimeSelection> timeSelection = Arrays.asList(new TimeSelection(null, null),

				new TimeSelection(LocalTime.of(4, 0), "4:00AM"), new TimeSelection(LocalTime.of(5, 0), "5:00AM"),
				new TimeSelection(LocalTime.of(6, 0), "6:00AM"), new TimeSelection(LocalTime.of(7, 0), "7:00AM"),
				new TimeSelection(LocalTime.of(8, 0), "8:00AM"), new TimeSelection(LocalTime.of(9, 0), "9:00AM"),
				new TimeSelection(LocalTime.of(10, 0), "10:00AM"), new TimeSelection(LocalTime.of(11, 0), "11:00AM"),
				new TimeSelection(LocalTime.of(12, 0), "12:00PM"), new TimeSelection(LocalTime.of(13, 0), "1:00PM"),
				new TimeSelection(LocalTime.of(14, 0), "2:00PM"), new TimeSelection(LocalTime.of(15, 0), "3:00PM"),
				new TimeSelection(LocalTime.of(16, 0), "4:00PM"), new TimeSelection(LocalTime.of(17, 0), "5:00PM"),
				new TimeSelection(LocalTime.of(18, 0), "6:00PM"), new TimeSelection(LocalTime.of(19, 0), "7:00PM"),
				new TimeSelection(LocalTime.of(20, 0), "8:00PM"), new TimeSelection(LocalTime.of(21, 0), "9:00PM"),
				new TimeSelection(LocalTime.of(22, 0), "10:00PM"));

		model.addAttribute("timeSelection", timeSelection);
	}

	/*
	 * Populates the Spring MVC model with available day selections.
	 *
	 * Provides numerical day values ranging from 1 to 31 for the date simulation
	 * interface.
	 */
	@ModelAttribute
	public void addDaysToModel(Model model) {
		List<Integer> dayOptions = new ArrayList<>();
		for (int i = 1; i <= 31; i++) {
			dayOptions.add(i);
			model.addAttribute("days", dayOptions);
		}
	}

	/*
	 * Populates the Spring MVC model with the available year selections for the
	 * date simulation interface.
	 */
	@ModelAttribute
	public void addYearsToModel(Model model) {
		List<Integer> yearOptions = new ArrayList<>();

		for (int i = 2026; i <= 2027; i++) {
			yearOptions.add(i);

			model.addAttribute("years", yearOptions);

		}

	}

	/*
	 * Updates the application's simulated current date using the month, day, and
	 * year values submitted by the user.
	 *
	 * Retrieves the existing CurrentDate entity, constructs a new LocalDate from
	 * the submitted values, and persists the updated date through the date service.
	 *
	 * Redirects to the dashboard after the update.
	 */

	@PostMapping("/updateDate")
	public String updateCurrentDate(@RequestParam("month") Integer month, @RequestParam("day") Integer day,
			@RequestParam("year") Integer year) {
		CurrentDate presentDate = dateService.getCurrentDateEntity(1);

		LocalDate newDate = LocalDate.of(year, month, day);
		presentDate.setDateNow(newDate);
		dateService.saveCurrentDate(presentDate);

		return "redirect:/dashboard";
	}

	/*
	 * Updates the application's simulated current time using the time value
	 * submitted by the user.
	 *
	 * Parses the submitted time into a LocalTime object, updates the existing
	 * CurrentTime entity, and persists the changes.
	 *
	 * Redirects to the dashboard after the update.
	 */
	@PostMapping("/updateTime")
	public String updateCurrentTime(@RequestParam("time") String time) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		CurrentTime presentTime = timeService.getCurrentTime(1);
		LocalTime newTime = LocalTime.parse(time, formatter);

		presentTime.setTimeNow(newTime);
		timeService.setCurrentTime(presentTime);

		return "redirect:/dashboard";
	}

	/*
	 * Displays the date and time simulation page.
	 */
	@GetMapping("/simulateDateTime")
	public String showDateTimeSimulation() {
		return "simulateDateTime";
	}

}
