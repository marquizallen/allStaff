package employee_management.Simulation.DateTime;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CurrentTimeRepoInterface extends JpaRepository<CurrentTime, Integer> {

}
