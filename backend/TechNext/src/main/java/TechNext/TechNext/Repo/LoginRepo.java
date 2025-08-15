package TechNext.TechNext.Repo;

import TechNext.TechNext.Entity.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface LoginRepo extends JpaRepository<Login, Integer> {

    Login findByEmail(String email);
List<Login> findAllByLoginId(int loginId);
}
