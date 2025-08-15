package TechNext.TechNext.Repo;

import TechNext.TechNext.Entity.Artical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ArticalRepo extends JpaRepository<Artical, Integer> {
    List<Artical> findAllByArticalId(int articalId);
}
