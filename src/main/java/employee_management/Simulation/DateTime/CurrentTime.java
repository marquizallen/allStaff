package employee_management.Simulation.DateTime;

import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
@Table(name = "time_now")
public class CurrentTime {

	private LocalTime timeNow;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

}
