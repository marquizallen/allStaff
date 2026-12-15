package employee_management.Controllers.MainViewControllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import employee_management.Repository.Services.InactiveUserService;
import employee_management.Repository.Entities.InactiveUserEntity;

@Controller
public class InactiveEmployeesController {

	private final InactiveUserService inactiveService;

	public InactiveEmployeesController(InactiveUserService inactiveService) {
		this.inactiveService = inactiveService;
	}

	/*
	 * Retrieves all inactive employee records from the repository and adds them to
	 * the model for display in the inactive employees view.
	 */
	@ModelAttribute
	public String getInactiveUsers(Model model) {
		List<InactiveUserEntity> listInactiveEmployees = inactiveService.getAllInfo();
		model.addAttribute("inactive_employees", listInactiveEmployees);
		return "/inactiveEmployees";

	}

	/*
	 * Displays the inactive employees page.
	 */
	@GetMapping("/inactiveEmployees")
	public String showInactiveEmployees() {
		return "inactive_employees";

	}

}
