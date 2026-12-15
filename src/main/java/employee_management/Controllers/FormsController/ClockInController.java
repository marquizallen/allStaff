package employee_management.Controllers.FormsController;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Entities.OnGoingShiftEntity;
import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Repository.Entities.ShiftSummaryEntity;
import employee_management.Repository.Services.EmploymentInfoService;
import employee_management.Repository.Services.ScheduleService;
import employee_management.Simulation.DateTime.CurrentDateService;
import employee_management.Simulation.DateTime.CurrentTimeService;
import employee_management.web.Converter.TimeConverter;

@Controller
public class ClockInController {

	private final CurrentDateService currentDate;
	private final CurrentTimeService currentTime;
	private final ScheduleService scheduleService;
	private final EmploymentInfoService employmentService;

	private final TimeConverter timeConverter;

	public ClockInController(CurrentDateService currentDate, CurrentTimeService currentTime,
			EmploymentInfoService employmentService, ScheduleService scheduleService, TimeConverter timeConverter) {

		this.scheduleService = scheduleService;
		this.currentDate = currentDate;
		this.currentTime = currentTime;
		this.employmentService = employmentService;
		this.timeConverter = timeConverter;
	}

	/*
	 * Populates the clock-in page with the current simulated date and time.
	 */
	private void populateClockInPage(Model model) {
		LocalDate dateNow = currentDate.getCurrentDate(1);

		String timeNow = timeConverter.convert(currentTime.getTimeNow(1)).getLabel();

		model.addAttribute("timeNow", timeNow);
		model.addAttribute("dateNow", dateNow);
	}

	/*
	 * Validates an employee's schedule before recording a clock-in.
	 * 
	 * Employees cannot clock in if they are not scheduled or if their scheduled
	 * starting time has not yet been reached.
	 * 
	 */
	@PostMapping("/punchIn")
	public String submitForm(@RequestParam("text") Integer id, Model model) {

		LocalDate dateNow = currentDate.getCurrentDate(1);
		LocalTime timeNow = currentTime.getTimeNow(1);

		List<ScheduleEntity> schedules = scheduleService.findByDate(dateNow);

		boolean employeeFound = false;
		for (ScheduleEntity schedule : schedules) {
			Integer employeeId = schedule.getEmployeeId();
			if (employeeId.equals(id)) {
				employeeFound = true;

				if (schedule.getStartTime() == null) {
					model.addAttribute("notScheduled", true);
					return "clockInPage";
				}

				else if (schedule.getStartTime().isAfter(timeNow)) {
					model.addAttribute("tooEarly", true);
					return "clockInPage";
				}

				else {
					OnGoingShiftEntity onGoing = new OnGoingShiftEntity();

					onGoing.setEmployeeId(id);
					onGoing.setDate(dateNow);
					onGoing.setWeekId(schedule.getWeekId());
					onGoing.setTimeIn(timeNow);

					scheduleService.clockIn(onGoing);
				}
				break;
			}
		}
		if (!employeeFound) {
			model.addAttribute("notScheduled", true);
		}
		populateClockInPage(model);
		return "clockInPage";
	}

	/*
	 * Records the employee's completed shift and calculates their earnings based on
	 * the elapsed working time and hourly pay rate.
	 */
	@PostMapping("/punchOut")
	public String punchOut(@RequestParam("text") Integer id) {

		List<OnGoingShiftEntity> onGoingShifts = scheduleService.findAllOnGoingShifts();
		LocalDate dateNow = currentDate.getCurrentDate(1);
		LocalTime timeNow = currentTime.getTimeNow(1);

		for (OnGoingShiftEntity onGoing : onGoingShifts) {
			Integer onGoingId = onGoing.getEmployeeId();

			if (onGoingId.equals(id)) {
				if (!onGoing.equals(null)) {

					ShiftSummaryEntity shiftSummary = new ShiftSummaryEntity();
					EmploymentInformation employee = employmentService.findById(id);

					double hourlyPay = employee.getHourlyRate();
					Duration duration = Duration.between(onGoing.getTimeIn(), timeNow);
					double hoursWorked = duration.toMillis() / 3_600_000.0;
					double totalPayout = hourlyPay * hoursWorked;

					shiftSummary.setEmployeeId(id);
					shiftSummary.setWeekId(onGoing.getWeekId());
					shiftSummary.setDate(dateNow);
					shiftSummary.setTimeIn(onGoing.getTimeIn());
					shiftSummary.setTimeOut(timeNow);
					shiftSummary.setTotalPayout(totalPayout);

					scheduleService.saveTimecard(shiftSummary);
					scheduleService.clockOut(onGoing.getId());
				}
			}

		}
		return "redirect:/dashboard";
	}

	/*
	 * 
	 * 
	 * Displays the clock-in page with the current simulated date and time.
	 */
	@GetMapping("/clockIn")
	public String showClockInPage(Model model) {
		populateClockInPage(model);
		return "clockInPage";
	}

}
