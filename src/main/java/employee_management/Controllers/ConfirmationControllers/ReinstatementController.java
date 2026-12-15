package employee_management.Controllers.ConfirmationControllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.GetMapping;

import employee_management.Repository.Entities.InactiveUserEntity;
import employee_management.Repository.Services.InactiveUserService;
import employee_management.Simulation.DateTime.CurrentDateService;

import java.time.LocalDate;

@Controller
public class ReinstatementController {

	private final CurrentDateService currentDate;
	private final InactiveUserService service;

	public ReinstatementController(CurrentDateService currentDate, InactiveUserService service) {
		this.currentDate = currentDate;
		this.service = service;
	}

	/*
	 * Provides employee reinstatement acknowledgement statements through the Spring
	 * MVC model for dynamic Thymeleaf rendering.
	 * 
	 * Keeps acknowledgement content separate from the presentation layer for
	 * improved readability and maintainability.
	 * 
	 **/

	@ModelAttribute
	public void populateCheckboxesDiv(Model model) {
		String pleaseReview = "" + "Please review the information below and confirm your acknowledgement "
				+ "by checking each box.";

		String reinstatement = "I understand that I am being reinstated to active employment " + "status effective "
				+ currentDate.getCurrentDate(1).toString() + ".";

		String approval = "I understand that my reinstatement is subject to the required "
				+ "Company approvals and applicable employment policies.";

		String employmentTerms = "I understand that reinstatement does not necessarily mean "
				+ "that my previous position, schedule, wages, benefits, or other employment "
				+ "terms will be restored unless specifically confirmed by the Company.";

		String workAuthorization = "I understand that I am not authorized to perform work "
				+ "until my reinstatement has been approved and my active employment status " + "has become effective.";

		String systemAccess = "I understand that access to Company systems, facilities, "
				+ "equipment, or other resources may be restored separately and may require "
				+ "additional authorization.";

		String policies = "I understand that upon reinstatement, I am expected to comply "
				+ "with all applicable Company policies, procedures, and requirements.";

		String informationAccurate = "I confirm that the information I have provided in "
				+ "connection with my reinstatement is accurate and complete.";

		String askQuestions = "I have had an opportunity to ask questions regarding my "
				+ "reinstatement and understand the information provided to me.";

		String reinstatementAcknowledgement = "I acknowledge that I have reviewed and understand "
				+ "the information provided regarding my reinstatement to active employment.";

		model.addAttribute("pleaseReview", pleaseReview);
		model.addAttribute("reinstatement", reinstatement);
		model.addAttribute("approval", approval);
		model.addAttribute("employmentTerms", employmentTerms);
		model.addAttribute("workAuthorization", workAuthorization);
		model.addAttribute("systemAccess", systemAccess);
		model.addAttribute("policies", policies);
		model.addAttribute("informationAccurate", informationAccurate);
		model.addAttribute("askQuestions", askQuestions);
		model.addAttribute("acknowledgement", reinstatementAcknowledgement);
	}

	/*
	 * Retrieves the inactive employee's information and current date to populate
	 * the employee reinstatement form.
	 * 
	 * Returns the Thymeleaf reinstatement page.
	 * 
	 */
	@GetMapping("/reinstatement_page/{id}")
	public String showReinstatementPage(@PathVariable int id, Model model) {
		InactiveUserEntity employee = service.getEmployeeById(id);
		LocalDate dateNow = currentDate.getCurrentDate(1);

		model.addAttribute("employee", employee);
		model.addAttribute("dateNow", dateNow);

		return "authentication_pages/reinstatement_page";

	}

}
