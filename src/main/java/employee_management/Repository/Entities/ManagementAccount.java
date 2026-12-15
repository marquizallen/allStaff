package employee_management.Repository.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "managers_user")
public class ManagementAccount {

	private String username;
	private String password;

	@Id
	private int id;

	public ManagementAccount() {
	}

}
