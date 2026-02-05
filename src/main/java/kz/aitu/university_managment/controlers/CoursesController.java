package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.dbfunction.coursesJpa;
import kz.aitu.university_managment.dto.CourseCreateDto;
import kz.aitu.university_managment.entities.course.courses;
import kz.aitu.university_managment.entities.course.electiveCourses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import kz.aitu.university_managment.dbfunction.dbservice.coursesService;

import javax.security.auth.Subject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class CoursesController {
    @Autowired
    ObjectMapper oMapper;
    @Autowired
    coursesJpa cJpa;
    @GetMapping("/course")
    public String getCourse(){
        String jsonMes=null;
        electiveCourses eC =new electiveCourses("web design", 1L, 5, 30);

        try{
            jsonMes=oMapper.writeValueAsString(eC);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/course")
    public String getAllCourse(@RequestBody CourseCreateDto course){
        String jsonMes=null;

        try{
            jsonMes=oMapper.writeValueAsString(course);
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    
// get_all, find, save, update, delete

    @GetMapping("/get_all_cources")
    public String getAllCourses(){
        String jsonMes=null;
        List<courses> crss=new ArrayList<courses>();
        crss=  cJpa.findAll();
        try{
            jsonMes=oMapper.writeValueAsString(crss);
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes +"/n ALL COURSES";
    }
    @GetMapping("/find_courses_by_id/{id}")
    public String findById(@PathVariable Long id){
        String jsonMes=null;

        Optional<courses> crs=  cJpa.findById(id);
        try{
            jsonMes=oMapper.writeValueAsString(crs.get());
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/update_courses/{id}")
    public String updateCourses(@PathVariable long id, @RequestParam String subject){
        String jsonMes=null;
        Optional<courses> crs=  cJpa.findById(id);
        crs.get().setSubject(subject);
        cJpa.save(crs.get());
        try {
            jsonMes = oMapper.writeValueAsString(crs.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }
    @PostMapping("/delete_course/{id}")
    public String deleteCourse(@PathVariable Long id) {
        String jsonMes = null;

        Optional<courses> crs = cJpa.findById(id);

        cJpa.delete(crs.get());
        try {
            jsonMes = oMapper.writeValueAsString(crs.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }


}
