package employee_management.Controllers.ConfirmationControllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Entities.InactiveUserEntity;

import employee_management.Repository.Services.EmploymentInfoService;
import employee_management.Repository.Services.PersonalInformationService;
import employee_management.Repository.Services.InactiveUserService;

import employee_management.Simulation.DateTime.CurrentDateService;
import java.time.LocalDate;

@Controller
public class DeactivateUserController {
	private final CurrentDateService currentDate;
	private final EmploymentInfoService employmentService;
	private final InactiveUserService inactiveService;

	public DeactivateUserController(CurrentDateService currentDate, PersonalInformationService personalService,
			EmploymentInfoService employmentService, InactiveUserService inactiveService) {

		this.currentDate = currentDate;
		this.employmentService = employmentService;
		this.inactiveService = inactiveService;
	}

	/*
	 * Populates the Spring MVC model with acknowledgement statements for the
	 * employee deactivation process.
	 * 
	 * Keeps the acknowledgement content separate from the Thymeleaf template for
	 * improved readability and maintainability.
	 * 
	 **/
	@ModelAttribute
	public void populateCheckboxesDiv(Model model) {
		String pleaseReview = "" + "Please review the information below and confirm your acknowledgement "
				+ "by checking each box.";

		String effectiveDate = "I understand that I am being placed on inactive employment " + "status effective "
				+ currentDate.getCurrentDate(1).toString();

		String notTermination = "I understand that this is not a termination, "
				+ "firing, or resignation of my employment.";

		String notScheduled = "I understand that while I am inactive, I "
				+ "am not scheduled or authorized to perform work unless " + "I receive approval from the company.";

		String benefitsAffected = "I understand that my hours, wages, benefits, scheduling, "
				+ "or other employment-related matters may be affected while I am inactive, "
				+ "in accordance with applicable company policies and law.";

		String dateNotGuaranteed = "I understand that inactive status does not "
				+ "guarantee a specific date or timeframe " + "for returning to active employment unless "
				+ "the Company provides one in writing.";

		String currentContact = "I understand that I am responsible for keeping "
				+ "my contact information current and responding to reasonable "
				+ "communications from the Company regarding my employment status.";

		String askQuestions = "I have had an opportunity to ask questions "
				+ "regarding my inactive status and understand the information " + "provided to me.";

		model.addAttribute("pleaseReview", pleaseReview);
		model.addAttribute("effectiveDate", effectiveDate);
		model.addAttribute("notTermination", notTermination);
		model.addAttribute("notScheduled", notScheduled);
		model.addAttribute("benefitsAffected", benefitsAffected);
		model.addAttribute("dateNotGuaranteed", dateNotGuaranteed);
		model.addAttribute("currentContact", currentContact);
		model.addAttribute("askQuestions", askQuestions);

	}

	/*
	 * Adds the final acknowledgement statements to the Spring MVC model for
	 * rendering in the Thymeleaf template.
	 * 
	 */
	@ModelAttribute
	public void populateAcknowledgementDiv(Model model) {
		String acknowledgment = "By checking the box below, I confirm that I have "
				+ "reviewed and understand the information above and acknowledge "
				+ "my placement on inactive employment status.";

		String hasReviewed = "This acknowledgment confirms that the employee "
				+ "has reviewed and acknowledged the information provided. "
				+ "It does not constitute a termination or resignation of employment.";

		model.addAttribute("acknowledgment", acknowledgment);
		model.addAttribute("hasReviewed", hasReviewed);

	}

	/*
	 * Retrieves the employee's employment information and current date to populate
	 * the employee deactivation form.
	 * 
	 * Returns the Thymeleaf deactivation page.
	 * 
	 */
	@GetMapping("/deactivate-employee/{id}")
	public String displayDeactivateForm(@PathVariable int id, Model model) {

		EmploymentInformation employment = employmentService.findById(id);
		LocalDate dateNow = currentDate.getCurrentDate(1);

		model.addAttribute("employment", employment);
		model.addAttribute("dateNow", dateNow);

		return "authentication_pages/deactive_employee";
	}

	/*
	 * Processes employee deactivation by preserving relevant employment information
	 * in the inactive employee record before removing the employee's active
	 * employment record.
	 * 
	 * Redirects to the deactivation confirmation page after processing.
	 * 
	 */

	@PostMapping("/deactivate_employee")
	public String deactivateEmployee(@ModelAttribute InactiveUserEntity inactiveUser, @RequestParam int employeeId) {

		EmploymentInformation employee = employmentService.findById(employeeId);

		inactiveUser.setId(employee.getId());
		inactiveUser.setLastDepartment(employee.getDepartment());
		inactiveUser.setLastEmployment(employee.getEmploymentType());
		inactiveUser.setLastPosition(employee.getPosition());
		inactiveUser.setDateDeactivated(currentDate.getCurrentDate(1));

		inactiveService.deactivateUser(inactiveUser);
		employmentService.deleteEmployeeById(employeeId);

		return "redirect:/deactivation_successful";
	}

}
