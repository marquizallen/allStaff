package employee_management.Controllers.MainViewControllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Services.EmploymentInfoService;

@Controller
public class EmployeesController {
	private final EmploymentInfoService employmentService;

	public EmployeesController(EmploymentInfoService employmentService) {
		this.employmentService = employmentService;
	}

	/*
	 * Retrieves all employee employment records from the repository and adds them
	 * to the model for display in the employees view.
	 */
	@ModelAttribute
	public String getAllUsers(Model model) {
		List<EmploymentInformation> listAllEmployees = employmentService.getAllInfo();
		model.addAttribute("employeesList", listAllEmployees);
		return "/employees";

	}

	/*
	 * Displays the employees page.
	 */
	@GetMapping("/employees")
	public String showEmployees() {
		return "employees";
	}

}
