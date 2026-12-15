package employee_management.Controllers.FormsController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import employee_management.Repository.Entities.PersonalInformation;
import employee_management.Repository.RepositoryInterfaces.EmploymentInfoRepository;
import employee_management.Repository.Services.PersonalInformationService;
import employee_management.Repository.Services.ScheduleService;
import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Services.EmploymentInfoService;

import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Repository.RepositoryInterfaces.ScheduleRepository;
import employee_management.web.models.IDNumber;
import employee_management.web.models.MonthOption;
import employee_management.web.models.TimeSelection;
import employee_management.web.models.Months;
import employee_management.web.models.Schedule;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class ScheduleController {

	private final EmploymentInfoService employmentService;
	private final ScheduleService scheduleService;

	public ScheduleController(PersonalInformationService service, EmploymentInfoService employmentService,
			ScheduleService scheduleService,

			EmploymentInfoRepository employmentRepo, ScheduleRepository scheduleRepo) {
		this.employmentService = employmentService;
		this.scheduleService = scheduleService;
	}

	/*
	 * 
	 * 
	 * Retrieves all the employee employment records and adds them to the model for
	 * display in the scheduling view.
	 * 
	 * 
	 */
	@ModelAttribute
	public String getAllUser(Model model) {
		List<EmploymentInformation> employees = employmentService.getAllInfo();
		List<PersonalInformation> personalInfo = new ArrayList<>();

		model.addAttribute("employees", employees);
		model.addAttribute("personalInfo", personalInfo);

		return "schedules";
	}

	/*
	 * 
	 * Provides month options for schedule date selection in the scheduling form.
	 * 
	 */
	@ModelAttribute
	public void addMonthsToModel(Model model) {
		List<MonthOption> monthOptions = Arrays.asList(new MonthOption(1, "January", Months.JANUARY),
				new MonthOption(2, "February", Months.FEBRUARY), new MonthOption(3, "March", Months.MARCH),
				new MonthOption(4, "April", Months.APRIL), new MonthOption(5, "May", Months.MAY),
				new MonthOption(6, "June", Months.JUNE), new MonthOption(7, "July", Months.JULY),
				new MonthOption(8, "August", Months.AUGUST), new MonthOption(9, "September", Months.SEPTEMBER),
				new MonthOption(10, "October", Months.OCTOBER), new MonthOption(11, "November", Months.NOVEMBER),
				new MonthOption(12, "DECEMBER", Months.DECEMBER));

		model.addAttribute("months", monthOptions);
	}

	/*
	 * 
	 * Provides time selections for employee shift start and end times.
	 *
	 * 
	 * Converts the selected time values into LocalTime objects for schedule
	 * processing.
	 * 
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
	 * 
	 * Provides available day options for schedule date selection.
	 * 
	 * 
	 * Also provides a separate list of the first six days for end-date selection.
	 *
	 */
	@ModelAttribute
	public void addDaysToModel(Model model) {

		List<Integer> dayOptions = new ArrayList<>();
		for (int i = 1; i <= 31; i++) {
			dayOptions.add(i);
			model.addAttribute("days", dayOptions);

		}
		List<Integer> endDate = new ArrayList<>();

		for (int i = 1; i < 7; i++) {
			endDate.add(dayOptions.get(i));
			model.addAttribute("endDate", endDate);
		}
	}

	/*
	 *
	 * Provides available year options (2026-2027) for scheduled date selection
	 * 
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
	 * Processes and saves employee work schedules.
	 *
	 *
	 * Creates a unique week ID shared by all submitted schedule entries. Converts
	 * the submitted date and time values into LocalDate and LocalTime objects.
	 *
	 *
	 * Allows employees to be marked as OFF by leaving their start and end times
	 * empty. Saves each employee's schedule entry to the schedule repository.
	 */
	@PostMapping("/submitSchedule")
	public String submitSchedule(@ModelAttribute EmploymentInformation employmentInfo,
			@ModelAttribute PersonalInformation personalInfo,

			@RequestParam("timeStart") String[] timeStart, @RequestParam("timeEnd") String[] timeEnd,
			@RequestParam("scheduledYear") int[] scheduledYear,

			@RequestParam("scheduledMonth") int[] scheduledMonth, @RequestParam("scheduledDay") int[] scheduledDay,
			@RequestParam("employeeId") int[] employeeIds) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

		int weekId = IDNumber.generateID();
		for (int i = 0; i < timeStart.length; i++) {

			ScheduleEntity schedule = new ScheduleEntity();
			LocalDate scheduledDate = LocalDate.of(scheduledYear[i], scheduledMonth[i], scheduledDay[i]);

			schedule.setDate(scheduledDate);
			schedule.setEmployeeId(employeeIds[i]);

			if (timeStart[i] == null || timeStart[i].isBlank() || timeEnd[i] == null || timeEnd[i].isBlank()) {

				// Employee is OFF
				schedule.setStartTime(null);
				schedule.setEndTime(null);

			} else {

				LocalTime startingTime = LocalTime.parse(timeStart[i], formatter);
				LocalTime endingTime = LocalTime.parse(timeEnd[i], formatter);

				schedule.setStartTime(startingTime);
				schedule.setEndTime(endingTime);
			}

			schedule.setWeekId(weekId);
			scheduleService.saveSchedule(schedule);
		}

		return "redirect:/dashboard";
	}

	@GetMapping("/schedule")
	public String showSchedules(@RequestParam(required = false) Integer startMonth,
			@RequestParam(required = false) Integer startDay, @RequestParam(required = false) Integer startYear,

			@RequestParam(required = false) Integer endMonth, @RequestParam(required = false) Integer endDay,
			@RequestParam(required = false) Integer endYear,

			Model model) {

		if (startMonth != null && startDay != null && startYear != null && endMonth != null && endDay != null
				&& endYear != null) {

			LocalDate startDate = LocalDate.of(startYear, startMonth, startDay);
			LocalDate endDate = LocalDate.of(endYear, endMonth, endDay);

			List<Schedule> dates = new ArrayList<>();

			LocalDate current = startDate;
			while (!current.isAfter(endDate)) {
				dates.add(new Schedule(current));
				current = current.plusDays(1);
			}
			model.addAttribute("dates", dates);
		}
		return "schedules";
	}
}
