package employee_management.Repository.RepositoryInterfaces;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import employee_management.Repository.Entities.EmploymentInformation;

@Repository
public interface EmploymentInfoRepository extends JpaRepository<EmploymentInformation, Integer> {

	List<EmploymentInformation> findByDepartment(String department);

	@Query("SELECT e.id FROM EmploymentInformation e")
	List<Integer> getEmployeeIds();
}
