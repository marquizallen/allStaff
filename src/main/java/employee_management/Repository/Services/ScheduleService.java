package employee_management.Repository.Services;

import employee_management.Repository.Entities.ScheduleEntity;
import employee_management.Repository.RepositoryInterfaces.OnGoingShiftsRepository;
import employee_management.Repository.RepositoryInterfaces.ScheduleRepository;
import employee_management.Repository.RepositoryInterfaces.ScheduleSummaryRepository;

import java.time.LocalDate;
import java.util.List;

import employee_management.Repository.Entities.OnGoingShiftEntity;
import employee_management.Repository.Entities.ShiftSummaryEntity;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScheduleService {

	private final ScheduleRepository scheduleRepository;
	private final ScheduleSummaryRepository scheduleSummaryRepo;
	private final OnGoingShiftsRepository onGoingRepo;

	public ScheduleService(ScheduleRepository scheduleRepository, ScheduleSummaryRepository scheduleSummaryRepo,
			OnGoingShiftsRepository onGoingRepo) {
		this.scheduleRepository = scheduleRepository;
		this.scheduleSummaryRepo = scheduleSummaryRepo;
		this.onGoingRepo = onGoingRepo;
	}

	public List<ScheduleEntity> findAll() {
		return scheduleRepository.findAll();

	}

	public List<ScheduleEntity> findByDate(LocalDate date) {
		return scheduleRepository.findByDate(date);
	}

	public List<ScheduleEntity> getWeeklyByWeekId(Integer weekId) {
		return scheduleRepository.findByWeekId(weekId);

	}

	public List<OnGoingShiftEntity> findAllOnGoingShifts() {
		return onGoingRepo.findAll();
	}

	public List<ShiftSummaryEntity> getShiftSummary() {
		return scheduleSummaryRepo.findAll();

	}

	public List<ShiftSummaryEntity> getByWeekId(Integer weekId) {
		return scheduleSummaryRepo.findByWeekId(weekId);
	}

	public OnGoingShiftEntity clockIn(OnGoingShiftEntity employee) {
		return onGoingRepo.save(employee);

	}

	public void clockOut(int id) {
		onGoingRepo.deleteById(id);

	}

	public ShiftSummaryEntity saveTimecard(ShiftSummaryEntity summary) {
		return scheduleSummaryRepo.save(summary);

	}

	public ScheduleEntity saveSchedule(ScheduleEntity schedule) {
		return scheduleRepository.save(schedule);
	}

	@Transactional
	public void deleteSchedulesByWeekId(Integer weekId) {
		scheduleRepository.deleteByWeekId(weekId);
	}

}
