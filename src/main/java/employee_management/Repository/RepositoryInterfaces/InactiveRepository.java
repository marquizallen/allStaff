package employee_management.Repository.RepositoryInterfaces;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import employee_management.Repository.Entities.InactiveUserEntity;

@Repository
public interface InactiveRepository extends JpaRepository<InactiveUserEntity, Integer> {

	@Query("SELECT i.id FROM InactiveUserEntity i")
	List<Integer> getEmployeeIds();

}
