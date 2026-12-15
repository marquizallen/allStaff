package employee_management.Controllers.MainViewControllers;

import org.springframework.stereotype.Controller;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogInController {

	/*
	 * Displays the login page for unauthenticated users.
	 *
	 * Checks whether a user is already authenticated and redirects authenticated
	 * users to the dashboard instead of displaying the login page again.
	 * 
	 */
	@GetMapping("/")
	public String showLogIn() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication != null && authentication.isAuthenticated()
				&& !(authentication instanceof AnonymousAuthenticationToken)) {
			return "redirect:/dashboard";
		}

		return "logInPage";
	}

}
