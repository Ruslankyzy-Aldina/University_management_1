package kz.aitu.university_managment.dbfunction;

import kz.aitu.university_managment.entities.course.courses;

import org.springframework.data.jpa.repository.JpaRepository;

public interface coursesJpa extends JpaRepository<courses, Long > {

}
