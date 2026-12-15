package employee_management.Repository.RepositoryInterfaces;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import employee_management.Repository.Entities.ShiftSummaryEntity;

@Repository
public interface ScheduleSummaryRepository extends JpaRepository<ShiftSummaryEntity, Integer> {

	List<ShiftSummaryEntity> findByWeekId(Integer weekId);

}
