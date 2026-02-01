package kz.aitu.university_managment.dbfunction.dbservice;

import kz.aitu.university_managment.entities.course.courses;
import org.springframework.stereotype.Service;
import kz.aitu.university_managment.dbfunction.coursesJpa;
import java.util.List;
import java.util.Optional;
@Service
public class coursesService {
    private coursesJpa cJpa;


    public List<courses> getAll(){
        return  cJpa.findAll();
    }

    public Optional<courses> findCourseById(Long id){
        return cJpa.findById(id);

    }

    public courses saveNewCourse(courses prof){

        return cJpa.save(prof);
    }

    public courses updateCourses(Long id){
        Optional<courses> prof=cJpa.findById(id);
        return cJpa.save(prof.get());
    }
    public void deleteCourse(Long id) {
        if (!cJpa.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        cJpa.deleteById(id);
    }
}
