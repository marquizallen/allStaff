package employee_management.Simulation.DateTime;

import java.time.LocalTime;
import org.springframework.stereotype.Service;

@Service
public class CurrentTimeService {

	private final CurrentTimeRepoInterface currentTimeRepo;

	public CurrentTimeService(CurrentTimeRepoInterface currentTimeRepo) {
		this.currentTimeRepo = currentTimeRepo;

	}

	public CurrentTime getCurrentTime(Integer id) {
		return currentTimeRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Current date with ID " + id + " was not found"));
	}

	public LocalTime getTimeNow(Integer id) {
		return getCurrentTime(id).getTimeNow();
	}

	public LocalTime setCurrentTime(Integer hour, Integer minute) {
		return LocalTime.of(hour, minute);

	}

	public CurrentTime setCurrentTime(CurrentTime currentTime) {
		return currentTimeRepo.save(currentTime);
	}

}
