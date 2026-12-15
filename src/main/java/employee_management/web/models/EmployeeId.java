package employee_management.web.models;

import java.util.Random;

public class EmployeeId {

	public static int generateId() {
		Random random = new Random();
		int max = 999999999;

		return random.nextInt(max);

	}

}
