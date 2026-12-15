package employee_management.Controllers.ScheduleControllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/*
 * Handles requests for the schedule management page.
 * 
 * Displays the dash board page containing navigation options 
 * for schedule creation and weekly schedule viewing.
 * 
 * */
@Controller
public class ScheduleManagerController {

	@GetMapping("/schedManager")
	public String showManageSched() {
		return "manage_schedule";
	}

}
