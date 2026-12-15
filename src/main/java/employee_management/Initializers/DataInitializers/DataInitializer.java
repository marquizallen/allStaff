package employee_management.Initializers.DataInitializers;

import java.time.LocalDate;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import employee_management.EmsProjectApplication;
import employee_management.Repository.Entities.PersonalInformation;
import employee_management.Repository.Services.PersonalInformationService;

import employee_management.Repository.Entities.ManagementAccount;
import employee_management.Repository.Services.ManagementUserService;
import employee_management.web.models.IDNumber;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class DataInitializer {

	public static void main(String[] args) {
		createManagementAcc(args);
		addNewEmployees(args);
		return;

	}

	// Creates a management account that you can use to log into the application.
	public static void createManagementAcc(String[] args) {
		ConfigurableApplicationContext context = new SpringApplicationBuilder(EmsProjectApplication.class)
				.web(WebApplicationType.SERVLET).run(args);

		ManagementUserService service = context.getBean(ManagementUserService.class);
		ManagementAccount newAccount = new ManagementAccount();

		PasswordEncoder encoder = new BCryptPasswordEncoder();

		String username = "management_team"; // Or you may enter a custom username of your own.
		String password = "1234"; // Or you may enter a custom password of your own

		String encodedPass = encoder.encode(password);

		newAccount.setUsername(username);
		newAccount.setPassword(encodedPass);

		service.save(newAccount);
		System.out.println("--------------------------");
		System.out.println("Username: " + username);
		System.out.println("Original password: " + password);
		System.out.println("Encoded password: " + encodedPass);
		System.out.println("Success!");
		System.out.println("--------------------------");

	}

	// Adds new employees to the table //
	public static void addNewEmployees(String[] args) {
		ConfigurableApplicationContext context = new SpringApplicationBuilder(EmsProjectApplication.class)
				.web(WebApplicationType.SERVLET).run(args);

		/*
		 * You're absolutely welcome to change some of the personal information here.
		 */

		PersonalInformationService service = context.getBean(PersonalInformationService.class);

		PersonalInformation lebron = new PersonalInformation();
		PersonalInformation cristiano = new PersonalInformation();
		PersonalInformation muhammad = new PersonalInformation();

		LocalDate dobSample = LocalDate.of(2000, 02, 02);

		lebron.setId(IDNumber.generateID());
		lebron.setFirstName("Lebron");
		lebron.setLastName("James");
		lebron.setGender("M");
		lebron.setDateOfBirth(dobSample);
		lebron.setContact("111-222-3333");
		lebron.setEmail("lebron@sampleEmailOnly.test");

		cristiano.setId(IDNumber.generateID());
		cristiano.setFirstName("Cristiano");
		cristiano.setLastName("Ronaldo");
		cristiano.setGender("M");
		cristiano.setDateOfBirth(dobSample);
		cristiano.setContact("222-333-2222");
		cristiano.setEmail("ronaldo@sampleEmailOnly.test");

		muhammad.setId(IDNumber.generateID());
		muhammad.setFirstName("Muhammad");
		muhammad.setLastName("Ali");
		muhammad.setGender("M");
		muhammad.setDateOfBirth(dobSample);
		muhammad.setContact("333-333-3333");
		muhammad.setEmail("muhammadAli@sampleEmailOnly.test");

		service.save(muhammad);
		service.save(lebron);
		service.save(cristiano);

		System.out.println("--------------------------");
		System.out.println("Personal Info Table has been successfully populated!");
		System.out.println("--------------------------");
		return;
	}
}
