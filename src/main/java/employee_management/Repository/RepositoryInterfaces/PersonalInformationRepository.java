package employee_management.Repository.RepositoryInterfaces;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import employee_management.Repository.Entities.PersonalInformation;

@Repository
public interface PersonalInformationRepository extends JpaRepository<PersonalInformation, Integer> {
	PersonalInformation findByFirstName(String firstName);

	Long findIdByFirstName(String username);

	@Query("SELECT p.id FROM PersonalInformation p")
	List<Integer> retrieveAllIds();

}
