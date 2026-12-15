package employee_management.Controllers.MainViewControllers;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.Repository.Entities.PersonalInformation;
import employee_management.web.Converter.DepartmentByIdConverter;

import employee_management.web.Converter.PositionIdByConverter;
import employee_management.web.models.DepartmentOptions;
import employee_management.web.models.Departments;
import employee_management.web.models.PositionsOptions;
import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Services.EmploymentInfoService;

@Controller
public class DepartmentsController {

	private final EmploymentInfoService employmentService;
	private final DepartmentByIdConverter departmentConverter;
	private final PositionIdByConverter positionConverter;

	public DepartmentsController(EmploymentInfoService employmentService,

			DepartmentByIdConverter departmentConverter, PositionIdByConverter positionConverter) {

		this.employmentService = employmentService;
		this.departmentConverter = departmentConverter;
		this.positionConverter = positionConverter;
	}

	/*
	 * Provides department options for employee department selection and filtering
	 * in the departments view.
	 */
	@ModelAttribute
	public void showDepartments(Model model) {

		List<DepartmentOptions> departments = Arrays.asList(
				new DepartmentOptions("MGMT", "Management", Departments.MANAGEMENT),
				new DepartmentOptions("FRONT", "Front End", Departments.FRONT_END),
				new DepartmentOptions("ELEC", "Electronics", Departments.ELECTRONICS),
				new DepartmentOptions("HARD", "Hardware", Departments.HARDWARE),
				new DepartmentOptions("APP", "Appliances", Departments.APPLIANCES),
				new DepartmentOptions("STOCK", "Stock Room", Departments.STOCK_ROOM),
				new DepartmentOptions("CUST", "Custodian", Departments.CUSTODIAN));

		model.addAttribute("departments", departments);

	}

	/*
	 * Retrieves employees assigned to the selected department.
	 *
	 * Converts stored position identifiers into readable position labels for
	 * display in the departments view.
	 *
	 * Adds the employee records and personal information list to the model.
	 */
	@GetMapping("/showEmployee")
	public String showEmployee(@RequestParam("department") String department, Model model) {
		List<EmploymentInformation> employees = employmentService.findByDepartment(department);
		List<PersonalInformation> personalInfo = new ArrayList<>();

		departmentConverter.convert(department);

		for (EmploymentInformation employee : employees) {
			PositionsOptions converted = positionConverter.convert(employee.getPosition());

			employee.setPosition(converted.getLabel());
		}

		model.addAttribute("employees", employees);
		model.addAttribute("personalInfo", personalInfo);

		return "/departments";

	}

	/*
	 * Displays the departments page.
	 */
	@GetMapping("/departments")
	public String showDepartmentPage() {
		return "departments";
	}

}
