package employee_management.Controllers.FormsController;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import employee_management.web.models.EmploymentType;
import employee_management.web.models.Departments;
import employee_management.web.models.Positions;
import employee_management.web.models.DepartmentOptions;
import employee_management.web.models.PositionsOptions;
import employee_management.web.models.EmploymentOptions;

import employee_management.Repository.Services.EmploymentInfoService;
import employee_management.Repository.Services.PersonalInformationService;
import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.Entities.PersonalInformation;
import employee_management.Repository.RepositoryInterfaces.EmploymentInfoRepository;
import employee_management.Repository.RepositoryInterfaces.InactiveRepository;

import employee_management.web.Converter.DepartmentByIdConverter;
import employee_management.web.Converter.EmploymentTypeByIdConverter;
import employee_management.web.Converter.PositionIdByConverter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class EmploymentInfoFormController {
	private final PersonalInformationService service;

	private final EmploymentInfoService employmentService;
	private final PositionIdByConverter positionConverter;

	private final DepartmentByIdConverter departmentConverter;
	private final EmploymentTypeByIdConverter employmentTypeConverter;

	private final InactiveRepository inactiveRepo;

	public EmploymentInfoFormController(

			PersonalInformationService service, EmploymentInfoRepository repository,
			EmploymentInfoService employmentService, PositionIdByConverter positionConverter,
			DepartmentByIdConverter departmentConverter, EmploymentTypeByIdConverter employmentTypeConverter,
			InactiveRepository inactiveRepo) {

		this.service = service;
		this.employmentService = employmentService;
		this.positionConverter = positionConverter;
		this.departmentConverter = departmentConverter;
		this.employmentTypeConverter = employmentTypeConverter;
		this.inactiveRepo = inactiveRepo;
	}

	/*
	 * 
	 * Provides employment type options for Thymeleaf forms.
	 * 
	 */
	@ModelAttribute
	public void addTypeToModel(Model model) {
		List<EmploymentOptions> employmentOptions = Arrays.asList(
				new EmploymentOptions("FT", "Full-Time", EmploymentType.FULL_TIME),
				new EmploymentOptions("PT", "Part-Time", EmploymentType.PART_TIME),
				new EmploymentOptions("SSNL", "Seasonal", EmploymentType.SEASONAL));
		model.addAttribute("employmentOpts", employmentOptions);
	}

	/*
	 * 
	 * Provides department options for employee information forms.
	 * 
	 */
	@ModelAttribute
	public void addDepartmentsToModel(Model model) {
		List<DepartmentOptions> deptOptions = Arrays.asList(
				new DepartmentOptions("MGMT", "Management", Departments.MANAGEMENT),
				new DepartmentOptions("FRONT", "Front End", Departments.FRONT_END),
				new DepartmentOptions("ELEC", "Electronics", Departments.ELECTRONICS),
				new DepartmentOptions("HARD", "Hardware", Departments.HARDWARE),
				new DepartmentOptions("APP", "Appliances", Departments.APPLIANCES),
				new DepartmentOptions("STOCK", "Stock Room", Departments.STOCK_ROOM),
				new DepartmentOptions("CUST", "Custodian", Departments.CUSTODIAN));
		model.addAttribute("departments", deptOptions);
	}

	/*
	 * 
	 * Provides available position options for employee information forms.
	 * 
	 */
	@ModelAttribute
	public void addPositionsToModel(Model model) {
		List<PositionsOptions> positionOptions = Arrays.asList(
				new PositionsOptions("ASM", "Assistant Store Manager", Positions.ASSISTANT_MANAGER),
				new PositionsOptions("COORD", "Coordinator", Positions.COORDINATOR),
				new PositionsOptions("ASSOC", "Associate", Positions.ASSOCIATE),
				new PositionsOptions("LEAD", "Lead", Positions.LEAD));

		model.addAttribute("positions", positionOptions);
	}

	/*
	 * 
	 * Retrieves an employee's personal and employment information.
	 * 
	 * 
	 * Converts stored employment identifiers into readable labels for display in
	 * the Thymeleaf view.
	 * 
	 */
	@GetMapping("/employeeInfo")
	public String showEmploymentInfo(@RequestParam int employeeId, Model model) {
		PersonalInformation employee = service.getPersonalInfoById(employeeId);
		EmploymentInformation employment = employmentService.findById(employeeId);

		PositionsOptions position = null;
		DepartmentOptions department = null;
		EmploymentOptions employmentType = null;

		if (employment != null && employment.getPosition() != null) {
			position = positionConverter.convert(employment.getPosition());
		}

		if (employment != null && employment.getDepartment() != null) {
			department = departmentConverter.convert(employment.getDepartment());
		}

		if (employment != null && employment.getEmploymentType() != null) {
			employmentType = employmentTypeConverter.convert(employment.getEmploymentType());
		}

		model.addAttribute("employment", employment);
		model.addAttribute("employee", employee);
		model.addAttribute("position", position);
		model.addAttribute("department", department);
		model.addAttribute("employmentType", employmentType);

		System.out.println(employee + " " + employeeId);

		return "forms/employmentinfo";
	}

	/*
	 * 
	 * Updates an employee's employment information.
	 *
	 * Removes the employee from the inactive records if they are returning to
	 * active employment.
	 * 
	 */
	@PostMapping("/updateEmployment")
	public String submitForm(@ModelAttribute EmploymentInformation employmentInfo, @RequestParam int employeeId) {

		List<Integer> inactiveIds = inactiveRepo.getEmployeeIds();

		employmentInfo.setId(employeeId);
		employmentService.save(employmentInfo);

		if (inactiveIds.contains(employeeId)) {
			inactiveRepo.deleteById(employeeId);
		}

		return "redirect:/dashboard";
	}

}
