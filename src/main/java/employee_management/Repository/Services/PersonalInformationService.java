package employee_management.Repository.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import employee_management.Repository.Entities.PersonalInformation;
import employee_management.Repository.RepositoryInterfaces.PersonalInformationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonalInformationService {

	@Autowired
	private PersonalInformationRepository repository;

	public List<PersonalInformation> getAllInfo() {
		return repository.findAll();
	}

	public PersonalInformation getPersonalInfoById(int id) {
		Optional<PersonalInformation> personalInfo = repository.findById(id);
		return personalInfo.orElseThrow(() -> new RuntimeException("Info not found"));

	}

	public List<PersonalInformation> getAllById(List<Integer> newEmployeeIds) {
		return repository.findAllById(newEmployeeIds);

	}

	public Long getIdByName(String name) {
		return repository.findIdByFirstName(name);

	}

	public PersonalInformation save(PersonalInformation personal) {
		return repository.save(personal);

	}

}
