package employee_management.Repository.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import employee_management.Repository.Entities.InactiveUserEntity;
import employee_management.Repository.RepositoryInterfaces.InactiveRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InactiveUserService {

	@Autowired
	private InactiveRepository repo;

	public List<InactiveUserEntity> getAllInfo() {
		return repo.findAll();
	}

	public InactiveUserEntity getEmployeeById(int id) {
		Optional<InactiveUserEntity> employeeInfo = repo.findById(id);
		return employeeInfo.orElse(null);
	}

	public List<Integer> getEmployeeIds() {
		return repo.getEmployeeIds();
	}

	public InactiveUserEntity deactivateUser(InactiveUserEntity user) {
		return repo.save(user);
	}

}
