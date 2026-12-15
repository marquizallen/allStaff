package employee_management.Simulation.DateTime;

import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class CurrentDateService {

	private final CurrentDateRepoInterface currentDateRepo;

	public CurrentDateService(CurrentDateRepoInterface currentDateRepo) {
		this.currentDateRepo = currentDateRepo;
	}

	public CurrentDate getCurrentDateEntity(Integer id) {
		return currentDateRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Current date with ID " + id + " was not found"));
	}

	public LocalDate getCurrentDate(Integer id) {
		return getCurrentDateEntity(id).getDateNow();
	}

	public CurrentDate saveCurrentDate(CurrentDate currentDate) {
		return currentDateRepo.save(currentDate);
	}

	public void deleteCurrentDate(Integer id) {
		if (!currentDateRepo.existsById(id)) {
			throw new RuntimeException("Current date with ID " + id + " was not found");
		}

		currentDateRepo.deleteById(id);
	}
}
