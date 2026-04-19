package az.idtech.sixthmonthtask.repository;

import az.idtech.sixthmonthtask.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {
}
