package kz.aitu.university_managment.dbfunction;


import kz.aitu.university_managment.entities.university.Uni;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UniJpa extends JpaRepository<Uni, Long > {
}
