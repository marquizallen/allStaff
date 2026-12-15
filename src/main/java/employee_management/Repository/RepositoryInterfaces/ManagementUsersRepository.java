package employee_management.Repository.RepositoryInterfaces;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import employee_management.Repository.Entities.ManagementAccount;

@Repository
public interface ManagementUsersRepository extends JpaRepository<ManagementAccount, Integer> {
	ManagementAccount findByUsername(String username);

}
