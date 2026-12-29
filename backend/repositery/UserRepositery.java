import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import DevPilot.backend.entity.User.java;

public interface UserRepositery extends JpaRepository<User, UUID> {
    Optional<User> findByGithubId(Long githubId);
}
