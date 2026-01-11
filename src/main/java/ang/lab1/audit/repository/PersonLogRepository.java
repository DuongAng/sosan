package ang.lab1.audit.repository;

import ang.lab1.audit.entity.PersonLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonLogRepository extends JpaRepository<PersonLog, Long> {
}
