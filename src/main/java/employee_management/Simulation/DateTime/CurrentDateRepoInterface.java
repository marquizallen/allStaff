package employee_management.Simulation.DateTime;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CurrentDateRepoInterface extends JpaRepository<CurrentDate, Integer> {

}
