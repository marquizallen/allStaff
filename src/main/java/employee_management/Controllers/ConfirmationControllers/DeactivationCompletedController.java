package employee_management.Controllers.ConfirmationControllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class DeactivationCompletedController {

	/*
	 * Provides confirmation messages to the Spring MVC model for rendering on the
	 * deactivation success page.
	 * 
	 */
	@ModelAttribute
	public void populatePage(Model model) {
		String header = "Employee has been deactivated and is no longer active.";
		String dashLabel = "Click the button below to return to the dashboard.";

		model.addAttribute("header", header);
		model.addAttribute("dashLabel", dashLabel);

	}

	/*
	 * Displays the employee deactivation confirmation page.
	 */
	@GetMapping("/deactivation_successful")
	public String deactivationSuccessful() {
		return "authentication_pages/deactivate_success";

	}
}
