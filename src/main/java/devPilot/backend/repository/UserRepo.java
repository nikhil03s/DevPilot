package devPilot.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import devPilot.backend.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, UUID> {
		
		@Query("SELECT u FROM User u WHERE u.githubId = :githubId")
		Optional<User> findByGithubId(Long githubId);
}
