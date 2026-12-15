package employee_management.Controllers.FormsController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.Repository.Entities.PersonalInformation;
import employee_management.Repository.Services.PersonalInformationService;

import employee_management.web.models.EmployeeId;
import employee_management.web.models.GenderOption;
import employee_management.web.models.Genders;
import employee_management.web.models.MonthOption;
import employee_management.web.models.Months;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/personalInfo")
public class PersonalInfoFormController {

	private final PersonalInformationService personalService;

	public PersonalInfoFormController(PersonalInformationService personalService) {
		this.personalService = personalService;
	}

	/*
	 * Provides gender options for the form.
	 */
	@ModelAttribute
	public void addGendersToModel(Model model) {
		List<GenderOption> genderOptions = Arrays.asList(new GenderOption("M", "Male", Genders.MALE),
				new GenderOption("F", "Female", Genders.FEMALE),
				new GenderOption("NB", "Non-Binary", Genders.NON_BINARY),
				new GenderOption("TRANS", "Transgender", Genders.TRANSGENDER),
				new GenderOption("PNTS", "Prefer Not To Say", Genders.PREFER_NOT_TO_SAY));

		model.addAttribute("genders", genderOptions);
	}

	/*
	 * Provides month options for date-of-birth selection.
	 */
	@ModelAttribute
	public void addMonthsToModel(Model model) {
		List<MonthOption> monthOptions = Arrays.asList(new MonthOption(1, "January", Months.JANUARY),
				new MonthOption(2, "February", Months.FEBRUARY), new MonthOption(3, "March", Months.MARCH),
				new MonthOption(4, "April", Months.APRIL), new MonthOption(5, "May", Months.MAY),
				new MonthOption(6, "June", Months.JUNE), new MonthOption(7, "July", Months.JULY),
				new MonthOption(8, "August", Months.AUGUST), new MonthOption(9, "September", Months.SEPTEMBER),
				new MonthOption(10, "October", Months.OCTOBER), new MonthOption(11, "November", Months.NOVEMBER),
				new MonthOption(12, "December", Months.DECEMBER));

		model.addAttribute("months", monthOptions);
	}

	/*
	 * Provides day options (1-31) for date-of-birth selection.
	 */
	@ModelAttribute
	public void addDaysToModel(Model model) {
		List<Integer> dayOptions = new ArrayList<>();
		for (int i = 1; i <= 31; i++) {
			dayOptions.add(i);
			model.addAttribute("days", dayOptions);
		}
	}

	/*
	 * Provides year options (1930-2008) for date-of-birth selection.
	 */
	@ModelAttribute
	public void addYearsToModel(Model model) {
		List<Integer> yearOptions = new ArrayList<>();

		for (int i = 1930; i <= 2008; i++) {
			yearOptions.add(i);

			model.addAttribute("years", yearOptions);

		}

	}

	/*
	 * Processes and saves an employee's personal information.
	 * 
	 * Checks required fields for empty values and returns the registration form if
	 * any required information is missing.
	 * 
	 * Generates an employee ID, converts the submitted birth date into a LocalDate,
	 * and saves the completed personal information to the repository.
	 */
	@PostMapping
	public String save(

			@ModelAttribute("personalInfo") PersonalInformation personalInfo, BindingResult result, Model model,
			HttpServletRequest request, @RequestParam int birthMonth, @RequestParam int birthDay,
			@RequestParam int birthYear) {

		model.addAttribute("firstNameNull", personalInfo.getFirstName().isBlank());
		model.addAttribute("lastNameNull", personalInfo.getLastName().isBlank());
		model.addAttribute("phoneNull", personalInfo.getContact().isBlank());
		model.addAttribute("emailNull", personalInfo.getEmail().isBlank());

		if (personalInfo.getFirstName().isBlank() || personalInfo.getLastName().isBlank()
				|| personalInfo.getContact().isBlank() || personalInfo.getEmail().isBlank()) {
			return "forms/registeremployee";

		} else {
			LocalDate dateOfBirth = LocalDate.of(birthYear, birthMonth, birthDay);
			personalInfo.setId(EmployeeId.generateId());
			personalInfo.setDateOfBirth(dateOfBirth);

			personalService.save(personalInfo);
		}
		return "redirect:/dashboard";
	}

	/*
	 * Displays the employee personal information registration form.
	 * 
	 * Initializes an empty PersonalInformation object and adds it to the model for
	 * data binding in the Thymeleaf view.
	 */
	@GetMapping()
	public String showPersonalInfoForm(Model model) {
		model.addAttribute("personalInfo", new PersonalInformation());
		return "forms/registeremployee";
	}
}
