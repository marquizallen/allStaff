package employee_management.Controllers.MainViewControllers;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import employee_management.Repository.Entities.PersonalInformation;

import employee_management.Repository.Services.PersonalInformationService;
import employee_management.Repository.Services.EmploymentInfoService;
import employee_management.Repository.Services.InactiveUserService;

@Controller
public class NewEmployeesController {
	private final EmploymentInfoService employmentService;
	private final PersonalInformationService personalService;
	private final InactiveUserService inactiveService;

	public NewEmployeesController(PersonalInformationService personalService, EmploymentInfoService employmentService,
			InactiveUserService inactiveService) {

		this.employmentService = employmentService;
		this.personalService = personalService;
		this.inactiveService = inactiveService;
	}

	/*
	 * Retrieves all employee personal information and identifies employees who have
	 * not yet been assigned employment information or added to the inactive
	 * employee records.
	 *
	 * Retrieves the matching employee records and adds them to the model for
	 * display in the new employees view.
	 */
	@ModelAttribute
	public String getAllUsers(Model model) {
		List<PersonalInformation> personalList = personalService.getAllInfo();
		List<Integer> allIdsFromEmployment = employmentService.getEmployeeIds();
		List<Integer> inactiveIdList = inactiveService.getEmployeeIds();
		List<Integer> newEmployeeIds = new ArrayList<>();

		for (PersonalInformation person : personalList) {
			if (!allIdsFromEmployment.contains(person.getId()) && (!inactiveIdList.contains(person.getId()))) {
				newEmployeeIds.add(person.getId());
			}
		}

		List<PersonalInformation> newUsers = personalService.getAllById(newEmployeeIds);
		model.addAttribute("newUsers", newUsers);
		return "/newEmployees";

	}

	/*
	 * Displays the new employees page.
	 */
	@GetMapping("/newEmployees")
	public String showNewEmployeePage() {
		return "newemployees";
	}

}
