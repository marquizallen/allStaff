package employee_management.Repository.RepositoryInterfaces;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import employee_management.Repository.Entities.ScheduleEntity;

@Repository
public interface ScheduleRepository extends JpaRepository<ScheduleEntity, Integer> {

	List<ScheduleEntity> findByDate(LocalDate date);

	List<ScheduleEntity> findByWeekId(Integer weekId);

	void deleteByWeekId(Integer weekId);

}
