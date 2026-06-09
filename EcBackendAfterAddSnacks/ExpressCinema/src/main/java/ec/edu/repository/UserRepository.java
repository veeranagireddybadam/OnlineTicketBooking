package ec.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ec.edu.model.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	User findByEmailAndPassword(String email, String password);
	
	boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

}
