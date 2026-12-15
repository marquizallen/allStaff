package employee_management.Simulation.DateTime;

import lombok.Data;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Data
@Entity
@Table(name = "dates")
public class CurrentDate {
	private LocalDate dateNow;

	@Id
	private Integer id;
}
