package employee_management.Repository.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import employee_management.Repository.Entities.ManagementAccount;
import employee_management.Repository.RepositoryInterfaces.ManagementUsersRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ManagementUserService {

	@Autowired
	private ManagementUsersRepository repository;

	public List<ManagementAccount> getAllManagers() {
		return repository.findAll();
	}

	public ManagementAccount getManagerById(int id) {
		Optional<ManagementAccount> managementAccount = repository.findById(id);
		return managementAccount.orElseThrow(() -> new RuntimeException("Manager Not Found"));

	}

	public ManagementAccount save(ManagementAccount management) {
		return repository.save(management);
	}

}
