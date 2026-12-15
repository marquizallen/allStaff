package employee_management.Repository.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import employee_management.Repository.Entities.EmploymentInformation;
import employee_management.Repository.RepositoryInterfaces.EmploymentInfoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmploymentInfoService {

	@Autowired
	private EmploymentInfoRepository repository;

	public List<EmploymentInformation> getAllInfo() {
		return repository.findAll();

	}

	public List<Integer> getEmployeeIds() {
		return repository.getEmployeeIds();
	}

	public List<EmploymentInformation> findByDepartment(String department) {
		return repository.findByDepartment(department);
	}

	public EmploymentInformation findById(int id) {
		Optional<EmploymentInformation> employmentInfo = repository.findById(id);
		return employmentInfo.orElse(null);
	}

	public EmploymentInformation save(EmploymentInformation employmentInfo) {
		return repository.save(employmentInfo);

	}

	public void deleteEmployeeById(Integer id) {
		repository.deleteById(id);
	}

}
