package TechNext.TechNext.Repo;

import TechNext.TechNext.Entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ReaderRepo extends JpaRepository<Reader, Integer> {

    boolean existsByEmail(String email);

    List<Reader> findAllByReaderId(int readerId);
}
