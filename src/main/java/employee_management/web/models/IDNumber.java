package employee_management.web.models;

import java.util.Random;

public class IDNumber {

	public static int generateID() {
		Random random = new Random();
		int max = 999999999;

		return random.nextInt(max);

	}
}
