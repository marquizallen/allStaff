package employee_management.Controllers.MainViewControllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.ui.Model;

import employee_management.Repository.Entities.ManagementAccount;
import employee_management.Repository.RepositoryInterfaces.ManagementUsersRepository;
import employee_management.Simulation.DateTime.CurrentDateService;
import employee_management.Simulation.DateTime.CurrentTime;
import employee_management.Simulation.DateTime.CurrentTimeService;
import employee_management.web.Converter.TimeConverter;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class DashboardController {

	@Autowired
	private CurrentTimeService timeService;

	@Autowired
	private CurrentDateService dateService;

	@Autowired
	private ManagementUsersRepository repo;

	@Autowired
	private TimeConverter timeConverter;

	/*
	 * Retrieves the authenticated management user's account information and obtains
	 * the current application date and time.
	 *
	 * Adds the username, current date, and current time to the model for display in
	 * the dashboard view.
	 */
	@GetMapping("/dashboard")
	public String showDashboard(Model model, Principal principal) {

		// Pass 1 because both current time and date
		// database is designed to maintain a single date record
		LocalDate dateNow = dateService.getCurrentDate(1);
		LocalTime timeNow = timeService.getTimeNow(1);

		String timeConverted = timeConverter.convert(timeNow).getLabel();

		String name = principal.getName();
		ManagementAccount managementAccount = repo.findByUsername(name);

		model.addAttribute("username", managementAccount.getUsername());
		model.addAttribute("dateNow", dateNow);
		model.addAttribute("timeNow", timeConverted);

		return "dashboard";

	}

	/*
	 * Advances the application time by four hours.
	 *
	 * Retrieves the current time, adds four hours, and saves the updated time to
	 * the repository.
	 */
	@PostMapping("/4-hours")
	public String fastForwardToFour() {
		CurrentTime timeRightNow = timeService.getCurrentTime(1);

		LocalTime timeNow = timeRightNow.getTimeNow();
		LocalTime newTime = timeNow.plusHours(4);

		timeRightNow.setTimeNow(newTime);
		timeService.setCurrentTime(timeRightNow);

		return "redirect:/dashboard";
	}

	/*
	 * Advances the application time by eight hours.
	 *
	 * Retrieves the current time, adds eight hours, and saves the updated time to
	 * the repository.
	 */
	@PostMapping("/8-hours")
	public String fastForwardToEight() {
		CurrentTime timeRightNow = timeService.getCurrentTime(1);

		LocalTime timeNow = timeRightNow.getTimeNow();
		LocalTime newTime = timeNow.plusHours(8);

		timeRightNow.setTimeNow(newTime);
		timeService.setCurrentTime(timeRightNow);

		return "redirect:/dashboard";
	}

}
