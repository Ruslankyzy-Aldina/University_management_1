package kz.aitu.university_managment.dbfunction;

import kz.aitu.university_managment.entities.professor.professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface professorJpa extends JpaRepository<professor, Long > {

}
